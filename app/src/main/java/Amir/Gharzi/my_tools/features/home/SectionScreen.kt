// 1.7 & 1.16 & 1.18
// ═══════════════════════════════════
// SECTION: Section Tools List Screen
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.features.home

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import Amir.Gharzi.my_tools.core.tools.ToolRegistry
import Amir.Gharzi.my_tools.core.tools.ToolSection
import Amir.Gharzi.my_tools.core.ui.MainScaffold
import Amir.Gharzi.my_tools.core.ui.ToolCard
import Amir.Gharzi.my_tools.ui.theme.getSectionAccentColor

/**
 * Screen displaying the list of tools for a specific section in a 2-column grid, wrapped in [MainScaffold].
 */
@Composable
fun SectionScreen(
    sectionId: String,
    viewModel: HomeViewModel,
    onNavigateToTool: (String) -> Unit,
    onNavigateToSearch: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToAbout: () -> Unit,
    onNavigateToDemo: () -> Unit,
    onTabClick: (ToolSection) -> Unit
) {
    val section = ToolSection.fromId(sectionId)
    val tools = ToolRegistry.getToolsForSection(section)
    val favorites by viewModel.favorites.collectAsState()
    val isDark = isSystemInDarkTheme()
    val accentColor = getSectionAccentColor(section, isDark)

    MainScaffold(
        title = stringResource(section.titleRes),
        accentColor = accentColor,
        selectedSection = section,
        onSearch = onNavigateToSearch,
        onSettings = onNavigateToSettings,
        onAbout = onNavigateToAbout,
        onDemo = onNavigateToDemo,
        onTabClick = onTabClick
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(tools, key = { it.id }) { tool ->
                val isFav = favorites.any { it.id == tool.id }
                ToolCard(
                    tool = tool,
                    isFavorite = isFav,
                    onToolClick = {
                        onNavigateToTool(tool.id)
                    },
                    onFavoriteClick = {
                        viewModel.toggleFavorite(tool.id)
                    }
                )
            }
        }
    }
}
