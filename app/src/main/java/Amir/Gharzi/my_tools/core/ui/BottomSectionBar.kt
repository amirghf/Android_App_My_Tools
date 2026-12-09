// 1.16
// ═══════════════════════════════════
// SECTION: Bottom Section Bar Component
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import Amir.Gharzi.my_tools.core.tools.ToolSection
import Amir.Gharzi.my_tools.ui.theme.My_ToolsTheme
import Amir.Gharzi.my_tools.ui.theme.getSectionAccentColor

/**
 * Bottom navigation bar for section switching (General, Electronics, Mechanics, Computer).
 */
@Composable
fun BottomSectionBar(
    selected: ToolSection?,
    onTabClick: (ToolSection) -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val sections = listOf(
        ToolSection.GENERAL,
        ToolSection.ELECTRONICS,
        ToolSection.MECHANICS,
        ToolSection.COMPUTER
    )

    NavigationBar(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        sections.forEach { section ->
            val isSelected = (selected == section)
            val accentColor = getSectionAccentColor(section, isDark)

            NavigationBarItem(
                selected = isSelected,
                onClick = { onTabClick(section) },
                icon = {
                    Icon(
                        painter = painterResource(section.iconRes),
                        contentDescription = stringResource(section.titleRes),
                        modifier = Modifier.size(24.dp)
                    )
                },
                label = {
                    Text(
                        text = stringResource(section.titleRes),
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = accentColor,
                    selectedTextColor = accentColor,
                    indicatorColor = accentColor.copy(alpha = 0.15f),
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}

// ───────── Previews ─────────

@Preview(name = "BottomSectionBar Light", showBackground = true)
@Composable
private fun BottomSectionBarLightPreview() {
    My_ToolsTheme(darkTheme = false) {
        BottomSectionBar(
            selected = ToolSection.ELECTRONICS,
            onTabClick = {}
        )
    }
}

@Preview(name = "BottomSectionBar Dark", showBackground = true)
@Composable
private fun BottomSectionBarDarkPreview() {
    My_ToolsTheme(darkTheme = true) {
        BottomSectionBar(
            selected = ToolSection.ELECTRONICS,
            onTabClick = {}
        )
    }
}
