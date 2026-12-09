// 1.7
// ═══════════════════════════════════
// SECTION: Tool Section Definition
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.tools

import Amir.Gharzi.my_tools.R

/**
 * Represents the four tool sections in the application.
 */
enum class ToolSection(
    val id: String,
    val titleRes: Int,
    val iconRes: Int
) {
    GENERAL("general", R.string.section_general, R.drawable.ic_general),
    ELECTRONICS("electronics", R.string.section_electronics, R.drawable.ic_electronics),
    MECHANICS("mechanics", R.string.section_mechanics, R.drawable.ic_mechanics),
    COMPUTER("computer", R.string.section_computer, R.drawable.ic_computer);

    companion object {
        fun fromId(id: String?): ToolSection = entries.find { it.id == id } ?: GENERAL
    }
}
