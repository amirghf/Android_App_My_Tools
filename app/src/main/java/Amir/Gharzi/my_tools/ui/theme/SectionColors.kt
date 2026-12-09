// 1.1 & 1.21
// ═══════════════════════════════════
// SECTION: Section Gradient Helper
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import Amir.Gharzi.my_tools.core.tools.MainTab
import Amir.Gharzi.my_tools.core.tools.ToolSection

/**
 * Returns a horizontal gradient Brush for the specified [ToolSection].
 * In dark theme, colors are rendered with 85% opacity.
 */
fun getSectionGradient(section: ToolSection, isDark: Boolean): Brush {
    val alpha = if (isDark) 0.85f else 1.0f
    val (startColor, endColor) = when (section) {
        ToolSection.GENERAL -> GeneralStart to GeneralEnd
        ToolSection.ELECTRONICS -> ElectronicsStart to ElectronicsEnd
        ToolSection.MECHANICS -> MechanicsStart to MechanicsEnd
        ToolSection.COMPUTER -> ComputerStart to ComputerEnd
    }
    return Brush.horizontalGradient(
        colors = listOf(
            startColor.copy(alpha = alpha),
            endColor.copy(alpha = alpha)
        )
    )
}

/**
 * Returns the primary accent color for the specified [ToolSection].
 */
fun getSectionAccentColor(section: ToolSection, isDark: Boolean): Color {
    val alpha = if (isDark) 0.85f else 1.0f
    val baseColor = when (section) {
        ToolSection.GENERAL -> GeneralStart
        ToolSection.ELECTRONICS -> ElectronicsStart
        ToolSection.MECHANICS -> MechanicsStart
        ToolSection.COMPUTER -> ComputerStart
    }
    return baseColor.copy(alpha = alpha)
}

/**
 * Returns the accent color of a bottom tab (section color, or amber for Favorites).
 */
fun getTabAccentColor(tab: MainTab, isDark: Boolean): Color {
    val section = tab.section
    if (section != null) return getSectionAccentColor(section, isDark)
    return FavoriteAccent.copy(alpha = if (isDark) 0.85f else 1.0f)
}
