package io.github.kdroidfilter.seforimapp.features.search

import io.github.kdroidfilter.seforimapp.core.presentation.text.findAllMatchesOriginal

internal data class SearchResultFindMatch(val rowIndex: Int, val start: Int)

internal fun findAdjacentSearchResultMatch(
    rowCount: Int,
    firstVisibleRow: Int,
    currentMatch: SearchResultFindMatch?,
    query: String,
    forward: Boolean,
    textAt: (Int) -> String,
): SearchResultFindMatch? {
    if (rowCount == 0 || query.trim().length < 2) return null

    val current = currentMatch?.takeIf { it.rowIndex in 0 until rowCount }
    val startRow = current?.rowIndex ?: firstVisibleRow.coerceIn(0, rowCount - 1)
    val startMatches = findAllMatchesOriginal(textAt(startRow), query)
    val nearby = if (forward) {
        startMatches.firstOrNull { current == null || it.first > current.start }
    } else {
        startMatches.lastOrNull { current == null || it.first < current.start }
    }
    if (nearby != null) return SearchResultFindMatch(startRow, nearby.first)

    val step = if (forward) 1 else -1
    var row = startRow
    repeat(rowCount - 1) {
        row = (row + step + rowCount) % rowCount
        val matches = findAllMatchesOriginal(textAt(row), query)
        val match = if (forward) matches.firstOrNull() else matches.lastOrNull()
        if (match != null) return SearchResultFindMatch(row, match.first)
    }

    val wrapped = if (forward) startMatches.firstOrNull() else startMatches.lastOrNull()
    return wrapped?.let { SearchResultFindMatch(startRow, it.first) }
}
