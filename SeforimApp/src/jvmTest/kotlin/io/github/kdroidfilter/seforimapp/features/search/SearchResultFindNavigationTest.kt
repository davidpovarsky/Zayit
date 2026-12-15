package io.github.kdroidfilter.seforimapp.features.search

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SearchResultFindNavigationTest {
    private val rows = listOf("no hit", "אב אב", "different", "אב אב")

    private fun find(
        current: SearchResultFindMatch? = null,
        forward: Boolean = true,
        visibleRow: Int = 1,
        items: List<String> = rows,
    ) = findAdjacentSearchResultMatch(items.size, visibleRow, current, "אב", forward, items::get)

    @Test
    fun `first navigation includes the visible row`() {
        assertEquals(SearchResultFindMatch(1, 0), find())
        assertEquals(SearchResultFindMatch(1, 3), find(forward = false))
    }

    @Test
    fun `next visits each occurrence in the same result before leaving the row`() {
        assertEquals(SearchResultFindMatch(1, 3), find(SearchResultFindMatch(1, 0)))
        assertEquals(SearchResultFindMatch(3, 0), find(SearchResultFindMatch(1, 3)))
    }

    @Test
    fun `previous enters a matching row at its last occurrence`() {
        assertEquals(SearchResultFindMatch(1, 3), find(SearchResultFindMatch(3, 0), forward = false))
        assertEquals(SearchResultFindMatch(1, 0), find(SearchResultFindMatch(1, 3), forward = false))
    }

    @Test
    fun `both directions wrap across rows and within a single result`() {
        assertEquals(SearchResultFindMatch(1, 0), find(SearchResultFindMatch(3, 3)))
        assertEquals(SearchResultFindMatch(3, 3), find(SearchResultFindMatch(1, 0), forward = false))
        assertEquals(SearchResultFindMatch(0, 0), find(SearchResultFindMatch(0, 3), items = listOf("אב אב")))
        assertEquals(SearchResultFindMatch(0, 3),
            find(SearchResultFindMatch(0, 0), forward = false, items = listOf("אב אב")))
    }

    @Test
    fun `empty and nonmatching results have no current match`() {
        assertNull(find(items = emptyList()))
        assertNull(find(items = listOf("absent")))
    }

    @Test
    fun `navigation returns a displayed Hebrew offset after case expansion`() {
        assertEquals(SearchResultFindMatch(0, 2), find(items = listOf("İ אָב")))
    }
}
