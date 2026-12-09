// 1.16 & 1.19 & 1.21 & 1.22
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
import Amir.Gharzi.my_tools.core.tools.MainTab
import Amir.Gharzi.my_tools.ui.theme.My_ToolsTheme
import Amir.Gharzi.my_tools.ui.theme.getTabAccentColor

/**
 * Bottom navigation bar with five tabs. Order comes from [MainTab.displayOrder]
 * (Favorites on the far right, then General, Electronics, Mechanics, Computer).
 */
@Composable
fun BottomSectionBar(
    selected: MainTab,
    onTabClick: (MainTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()

    NavigationBar(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        MainTab.displayOrder.forEach { tab ->
            val accentColor = getTabAccentColor(tab, isDark)

            NavigationBarItem(
                selected = (tab == selected),
                onClick = { onTabClick(tab) },
                icon = {
                    Icon(
                        painter = painterResource(tab.iconRes),
                        contentDescription = stringResource(tab.titleRes),
                        modifier = Modifier.size(24.dp)
                    )
                },
                label = {
                    Text(
                        text = stringResource(tab.tabLabelRes),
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
        BottomSectionBar(selected = MainTab.ELECTRONICS, onTabClick = {})
    }
}

@Preview(name = "BottomSectionBar Dark", showBackground = true)
@Composable
private fun BottomSectionBarDarkPreview() {
    My_ToolsTheme(darkTheme = true) {
        BottomSectionBar(selected = MainTab.FAVORITES, onTabClick = {})
    }
}
