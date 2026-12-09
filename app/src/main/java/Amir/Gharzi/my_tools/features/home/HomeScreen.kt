// 1.6 & 1.9 & 1.15 & 1.16
// ═══════════════════════════════════
// SECTION: Home Screen UI
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.features.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import Amir.Gharzi.my_tools.BuildConfig
import Amir.Gharzi.my_tools.R
import Amir.Gharzi.my_tools.core.tools.ToolItem
import Amir.Gharzi.my_tools.core.tools.ToolSection
import Amir.Gharzi.my_tools.core.ui.BottomSectionBar
import Amir.Gharzi.my_tools.core.ui.SectionCard
import Amir.Gharzi.my_tools.core.ui.ToolCard

/**
 * Main dashboard screen displaying top bar, 2x2 section grid, favorites, and recents.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onNavigateToSection: (String) -> Unit,
    onNavigateToTool: (String) -> Unit,
    onNavigateToSearch: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToAbout: () -> Unit,
    onNavigateToDemo: () -> Unit,
    onTabClick: (ToolSection) -> Unit
) {
    val favorites by viewModel.favorites.collectAsState()
    val recents by viewModel.recents.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomSectionBar(
                selected = null,
                onTabClick = onTabClick
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // ── Top Header ──
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.combinedClickable(
                        onClick = {},
                        onLongClick = {
                            if (BuildConfig.DEBUG) {
                                onNavigateToDemo()
                            }
                        }
                    )
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onNavigateToSearch) {
                        Icon(
                            painter = painterResource(R.drawable.ic_search),
                            contentDescription = stringResource(R.string.search),
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    IconButton(onClick = onNavigateToSettings) {
                        Icon(
                            painter = painterResource(R.drawable.ic_settings),
                            contentDescription = stringResource(R.string.settings),
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    IconButton(onClick = onNavigateToAbout) {
                        Icon(
                            painter = painterResource(R.drawable.ic_info),
                            contentDescription = stringResource(R.string.about),
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ── 2x2 Section Grid ──
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    SectionCard(
                        section = ToolSection.GENERAL,
                        toolCount = viewModel.getToolCount(ToolSection.GENERAL),
                        onClick = { onNavigateToSection(ToolSection.GENERAL.id) },
                        modifier = Modifier.weight(1f)
                    )
                    SectionCard(
                        section = ToolSection.ELECTRONICS,
                        toolCount = viewModel.getToolCount(ToolSection.ELECTRONICS),
                        onClick = { onNavigateToSection(ToolSection.ELECTRONICS.id) },
                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    SectionCard(
                        section = ToolSection.MECHANICS,
                        toolCount = viewModel.getToolCount(ToolSection.MECHANICS),
                        onClick = { onNavigateToSection(ToolSection.MECHANICS.id) },
                        modifier = Modifier.weight(1f)
                    )
                    SectionCard(
                        section = ToolSection.COMPUTER,
                        toolCount = viewModel.getToolCount(ToolSection.COMPUTER),
                        onClick = { onNavigateToSection(ToolSection.COMPUTER.id) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // ── Favorites Section ──
            if (favorites.isNotEmpty()) {
                Spacer(modifier = Modifier.height(28.dp))
                Text(
                    text = stringResource(R.string.favorites),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(12.dp))

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(horizontal = 4.dp)
                ) {
                    items(favorites, key = { it.id }) { tool ->
                        ToolCard(
                            tool = tool,
                            isFavorite = true,
                            onToolClick = { onNavigateToTool(tool.id) },
                            onFavoriteClick = { viewModel.toggleFavorite(tool.id) },
                            modifier = Modifier.width(160.dp)
                        )
                    }
                }
            }

            // ── Recently Used Section ──
            if (recents.isNotEmpty()) {
                Spacer(modifier = Modifier.height(28.dp))
                Text(
                    text = stringResource(R.string.recent),
                    style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(12.dp))

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(horizontal = 4.dp)
                ) {
                    items(recents, key = { it.id }) { tool ->
                        val isFav = favorites.any { it.id == tool.id }
                        ToolCard(
                            tool = tool,
                            isFavorite = isFav,
                            onToolClick = { onNavigateToTool(tool.id) },
                            onFavoriteClick = { viewModel.toggleFavorite(tool.id) },
                            modifier = Modifier.width(160.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
