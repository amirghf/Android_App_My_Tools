// 1.21 & 1.22
// ═══════════════════════════════════
// SECTION: Main Tabs Definition
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.tools

import androidx.annotation.StringRes
import Amir.Gharzi.my_tools.R

/**
 * The five bottom tabs: Favorites plus the four tool sections.
 * [section] is null for the Favorites tab.
 */
enum class MainTab(
    val id: String,
    @param:StringRes val tabLabelRes: Int,
    @param:StringRes val titleRes: Int,
    val iconRes: Int,
    val section: ToolSection?
) {
    FAVORITES("favorites", R.string.tab_favorites, R.string.favorites, R.drawable.ic_star_filled, null),
    GENERAL("general", R.string.section_general, R.string.section_general, ToolSection.GENERAL.iconRes, ToolSection.GENERAL),
    ELECTRONICS("electronics", R.string.section_electronics, R.string.section_electronics, ToolSection.ELECTRONICS.iconRes, ToolSection.ELECTRONICS),
    MECHANICS("mechanics", R.string.section_mechanics, R.string.section_mechanics, ToolSection.MECHANICS.iconRes, ToolSection.MECHANICS),
    COMPUTER("computer", R.string.section_computer, R.string.section_computer, ToolSection.COMPUTER.iconRes, ToolSection.COMPUTER);

    companion object {
        /**
         * Visual order from left to right (layout is LTR).
         * From the right: Favorites, General, Electronics, Mechanics, Computer.
         */
        val displayOrder: List<MainTab> = listOf(COMPUTER, MECHANICS, ELECTRONICS, GENERAL, FAVORITES)

        fun fromId(id: String?): MainTab = entries.find { it.id == id } ?: FAVORITES
    }
}
