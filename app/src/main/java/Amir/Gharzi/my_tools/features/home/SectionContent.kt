// 1.7 & 1.21
// ═══════════════════════════════════
// SECTION: Section Tools Grid Content
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.features.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import Amir.Gharzi.my_tools.core.tools.ToolRegistry
import Amir.Gharzi.my_tools.core.tools.ToolSection
import Amir.Gharzi.my_tools.core.ui.ToolCard

/**
 * Two-column grid of the tools of one section (content only; bars live in MainShell).
 */
@Composable
fun SectionContent(
    section: ToolSection,
    favoriteIds: Set<String>,
    scaffoldPadding: PaddingValues,
    onToolClick: (String) -> Unit,
    onFavoriteClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val tools = remember(section) { ToolRegistry.getToolsForSection(section) }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier
            .fillMaxSize()
            .padding(scaffoldPadding),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(tools, key = { it.id }) { tool ->
            ToolCard(
                tool = tool,
                isFavorite = tool.id in favoriteIds,
                onToolClick = { onToolClick(tool.id) },
                onFavoriteClick = { onFavoriteClick(tool.id) }
            )
        }
    }
}
