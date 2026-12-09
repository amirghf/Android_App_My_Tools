// 1.22
// ═══════════════════════════════════
// SECTION: Favorites Tab Content
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.features.home

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import Amir.Gharzi.my_tools.R
import Amir.Gharzi.my_tools.core.debug.DebugLog
import Amir.Gharzi.my_tools.core.debug.DebugTags
import Amir.Gharzi.my_tools.core.ui.ToolCard
import Amir.Gharzi.my_tools.ui.theme.FavoriteAccent

/**
 * Content of the Favorites tab: favorite tools, then recently used tools.
 */
@Composable
fun FavoritesContent(
    uiState: HomeUiState,
    scaffoldPadding: PaddingValues,
    onToolClick: (String) -> Unit,
    onFavoriteClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(uiState.isLoaded, uiState.favorites.size, uiState.recents.size) {
        DebugLog.i(
            DebugTags.DBG_14_FAVORITES_TAB,
            "loaded=${uiState.isLoaded}, favorites=${uiState.favorites.size}, recents=${uiState.recents.size}"
        )
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier
            .fillMaxSize()
            .padding(scaffoldPadding),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Nothing is shown until DataStore has loaded (no empty-state flash)
        if (uiState.isLoaded) {
            item(key = "header_favorites", span = { GridItemSpan(maxLineSpan) }) {
                SectionHeader(titleRes = R.string.favorites)
            }

            if (uiState.favorites.isEmpty()) {
                item(key = "empty_favorites", span = { GridItemSpan(maxLineSpan) }) {
                    EmptyFavoritesCard()
                }
            } else {
                items(uiState.favorites, key = { "fav_" + it.id }) { tool ->
                    ToolCard(
                        tool = tool,
                        isFavorite = true,
                        onToolClick = { onToolClick(tool.id) },
                        onFavoriteClick = { onFavoriteClick(tool.id) }
                    )
                }
            }

            if (uiState.recents.isNotEmpty()) {
                item(key = "header_recents", span = { GridItemSpan(maxLineSpan) }) {
                    SectionHeader(titleRes = R.string.recent)
                }
                items(uiState.recents, key = { "rec_" + it.id }) { tool ->
                    ToolCard(
                        tool = tool,
                        isFavorite = tool.id in uiState.favoriteIds,
                        onToolClick = { onToolClick(tool.id) },
                        onFavoriteClick = { onFavoriteClick(tool.id) }
                    )
                }
            }
        }
    }
}

// ───────── Private parts ─────────

@Composable
private fun SectionHeader(@StringRes titleRes: Int) {
    Text(
        text = stringResource(titleRes),
        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(top = 4.dp)
    )
}

@Composable
private fun EmptyFavoritesCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_star_outline),
                contentDescription = null,
                tint = FavoriteAccent,
                modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.favorites_empty),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(R.string.favorites_empty_hint),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}
