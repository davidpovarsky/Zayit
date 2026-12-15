package io.github.kdroidfilter.seforimapp.core.presentation.text

/*
 * Utilities to perform Hebrew-aware, diacritic-insensitive search.
 * Strips nikud (vowel points) and ta'amim (cantillation) and normalizes final letters
 * to their base forms for matching, while preserving a mapping back to original indices
 * so we can highlight the right character ranges.
 */

private const val HEBREW_MAQAF = '\u05BE'

/** True for nikud (vowel points) and ta'amim (cantillation) characters. */
private fun isNikudOrTeamim(c: Char): Boolean =
    (c.code in 0x0591..0x05AF) ||
        // teamim
        (c.code in 0x05B0..0x05BD) ||
        // nikud + meteg
        (c == '\u05C1') ||
        (c == '\u05C2') ||
        (c == '\u05C7')

// Search also folds rafe and the Masoretic upper/lower dots. Keep the
// display map aligned with the renderer, which retains those three marks.
private fun isSearchMark(c: Char): Boolean =
    isNikudOrTeamim(c) || c == '\u05BF' || c == '\u05C4' || c == '\u05C5'

private fun isIgnoredForSearch(c: Char): Boolean = isSearchMark(c) || c == '\u05F4' || c == '\u05F3'

/**
 * Returns the string without nikud+teamim and an index map from plain index -> original index.
 */
fun stripDiacriticsWithMap(src: String): Pair<String, IntArray> {
    val out = StringBuilder(src.length)
    val map = IntArray(src.length)
    var count = 0
    var i = 0
    while (i < src.length) {
        val ch = src[i]
        if (!isIgnoredForSearch(ch)) {
            out.append(ch)
            map[count++] = i
        }
        i++
    }
    val arr = if (count == map.size) map else map.copyOf(count)
    return out.toString() to arr
}

/**
 * Strips ONLY nikud+teamim (keeping geresh/gershayim ׳ ״), mirroring
 * [io.github.kdroidfilter.seforimlibrary.core.text.HebrewTextUtils.removeAllDiacritics] — the
 * function that produces the text actually rendered when diacritics are hidden. Returns the
 * stripped string plus an index map from stripped index -> original index.
 *
 * Use this (not [stripDiacriticsWithMap], which also drops ׳ ״ for search matching) whenever
 * offsets must line up with the displayed, diacritics-hidden text.
 */
fun stripNikudTeamimWithMap(src: String): Pair<String, IntArray> {
    val out = StringBuilder(src.length)
    val map = IntArray(src.length)
    var count = 0
    for (i in src.indices) {
        val ch = src[i]
        if (!isNikudOrTeamim(ch)) {
            out.append(ch)
            map[count++] = i
        }
    }
    val arr = if (count == map.size) map else map.copyOf(count)
    return out.toString() to arr
}

internal fun replaceFinalsWithBase(text: String): String =
    text
        .replace('\u05DA', '\u05DB') // ך -> כ
        .replace('\u05DD', '\u05DE') // ם -> מ
        .replace('\u05DF', '\u05E0') // ן -> נ
        .replace('\u05E3', '\u05E4') // ף -> פ
        .replace('\u05E5', '\u05E6') // ץ -> צ

internal fun normalizeQueryForHebrew(raw: String): String =
    normalizeHebrewForMatch(raw.trim().filterNot(::isIgnoredForSearch)).lowercase()

private fun normalizeHebrewForMatch(text: String): String =
    replaceFinalsWithBase(text).replace(HEBREW_MAQAF, ' ')

internal fun mapToOrigIndex(
    mapToOrig: IntArray,
    plainIndex: Int,
): Int {
    if (mapToOrig.isEmpty()) return plainIndex
    val idx = plainIndex.coerceIn(0, mapToOrig.size - 1)
    return mapToOrig[idx]
}

/**
 * Maps original index -> stripped index for the diacritics-hidden display text. Strips ONLY
 * nikud+teamim (keeps ׳ ״), matching `HebrewTextUtils.removeAllDiacritics` so offsets line up
 * with what is rendered. `result[origIndex]` is the stripped index, or -1 if that character
 * was stripped.
 */
fun createOriginalToStrippedMap(src: String): IntArray {
    val result = IntArray(src.length) { -1 }
    var strippedIndex = 0
    for (i in src.indices) {
        if (!isNikudOrTeamim(src[i])) {
            result[i] = strippedIndex
            strippedIndex++
        }
    }
    return result
}

/**
 * Maps an [originalOffset] (with diacritics) to the stripped text. If it points to a
 * stripped character, returns the next valid stripped position.
 */
fun mapOriginalToStripped(
    originalOffset: Int,
    originalToStrippedMap: IntArray,
): Int {
    if (originalToStrippedMap.isEmpty()) return originalOffset
    // Notes and highlights call this for both endpoints. Most offsets
    // already have a display index; avoid counting the entire chapter.
    val start = originalOffset.coerceAtLeast(0)
    for (i in start until originalToStrippedMap.size) {
        val mapped = originalToStrippedMap[i]
        if (mapped >= 0) return mapped
    }
    // A contiguous display map ends one past the last retained character.
    for (i in minOf(start, originalToStrippedMap.size) - 1 downTo 0) {
        val mapped = originalToStrippedMap[i]
        if (mapped >= 0) return mapped + 1
    }
    return 0
}

/**
 * Find all diacritic-insensitive matches of [query] in [text], returning original
 * character index ranges [start, end) suitable for highlighting.
 */
internal fun findAllMatchesOriginal(
    text: String,
    query: String,
): List<IntRange> {
    val q = normalizeQueryForHebrew(query)
    if (q.length < 2 || q.isBlank()) return emptyList()

    val (plain, map) = stripDiacriticsWithMap(text)
    val normalized = normalizeHebrewForMatch(plain)
    val plainSearch = normalized.lowercase()
    val searchMap =
        if (plainSearch.length == map.size) map else mapLowercaseExpansion(normalized, plainSearch.length, map)

    val out = mutableListOf<IntRange>()
    var from = 0
    while (from <= plainSearch.length - q.length) {
        val idx = plainSearch.indexOf(q, startIndex = from)
        if (idx == -1) break
        val startOrig = mapToOrigIndex(searchMap, idx)
        var endOrig = mapToOrigIndex(searchMap, idx + q.length - 1) + 1
        while (endOrig < text.length && isSearchMark(text[endOrig])) endOrig++
        if (endOrig > startOrig) out += (startOrig until endOrig)
        from = idx + q.length
    }
    return out
}

// Root lowercase can expand a code point, such as İ to i and a combining dot.
private fun mapLowercaseExpansion(text: String, length: Int, original: IntArray): IntArray {
    val expanded = IntArray(length)
    var sourceOffset = 0
    var targetOffset = 0
    while (sourceOffset < text.length) {
        val sourceWidth = Character.charCount(text.codePointAt(sourceOffset))
        val lowercaseWidth = text.substring(sourceOffset, sourceOffset + sourceWidth).lowercase().length
        repeat(lowercaseWidth) { offset ->
            expanded[targetOffset++] = original[sourceOffset + offset.coerceAtMost(sourceWidth - 1)]
        }
        sourceOffset += sourceWidth
    }
    return expanded
}
