// 1.22
// ═══════════════════════════════════
// SECTION: Main Tab Unit Tests
// ═══════════════════════════════════
package Amir.Gharzi.my_tools

import Amir.Gharzi.my_tools.core.tools.MainTab
import Amir.Gharzi.my_tools.core.tools.ToolSection
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MainTabUnitTest {

    @Test
    fun displayOrder_hasFiveTabs_computerFirst_favoritesLast() {
        assertEquals(5, MainTab.displayOrder.size)
        assertEquals(MainTab.COMPUTER, MainTab.displayOrder.first())
        assertEquals(MainTab.FAVORITES, MainTab.displayOrder.last())
    }

    @Test
    fun fromId_unknownOrNull_fallsBackToFavorites() {
        assertEquals(MainTab.FAVORITES, MainTab.fromId("xyz"))
        assertEquals(MainTab.FAVORITES, MainTab.fromId(null))
    }

    @Test
    fun fromId_knownIds_returnMatchingTab() {
        assertEquals(MainTab.MECHANICS, MainTab.fromId("mechanics"))
        assertEquals(ToolSection.ELECTRONICS, MainTab.ELECTRONICS.section)
        assertNull(MainTab.FAVORITES.section)
    }
}
