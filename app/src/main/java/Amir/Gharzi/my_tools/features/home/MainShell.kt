// 1.21 & 1.22
// ═══════════════════════════════════
// SECTION: Main Shell (top bar + tab content + bottom bar)
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.features.home

import android.os.SystemClock
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import Amir.Gharzi.my_tools.core.debug.DebugLog
import Amir.Gharzi.my_tools.core.debug.DebugTags
import Amir.Gharzi.my_tools.core.tools.MainTab
import Amir.Gharzi.my_tools.core.ui.MainScaffold
import Amir.Gharzi.my_tools.ui.theme.getTabAccentColor

/**
 * Single screen holding the fixed top bar and bottom tab bar.
 * Switching tabs only swaps the content in the middle (no navigation, no animation).
 * The selected tab survives navigation to a tool and back (rememberSaveable).
 */
@Composable
fun MainShell(
    viewModel: HomeViewModel,
    onNavigateToTool: (String) -> Unit,
    onNavigateToSearch: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToAbout: () -> Unit,
    onNavigateToDemo: () -> Unit
) {
    // ───────── State ─────────
    var selectedTabId by rememberSaveable { mutableStateOf(MainTab.FAVORITES.id) }
    val selectedTab = MainTab.fromId(selectedTabId)
    var clickTimeMs by remember { mutableLongStateOf(0L) }
    val uiState by viewModel.uiState.collectAsState()
    val isDark = isSystemInDarkTheme()

    // Back from any other tab goes to Favorites first; from Favorites the app closes
    BackHandler(enabled = selectedTab != MainTab.FAVORITES) {
        selectedTabId = MainTab.FAVORITES.id
    }

    // Debug: time from tab click until the new tab content is composed
    LaunchedEffect(selectedTabId) {
        if (clickTimeMs != 0L) {
            DebugLog.d(
                DebugTags.DBG_13_TAB_SWITCH,
                "tab=$selectedTabId, composeDelayMs=${SystemClock.elapsedRealtime() - clickTimeMs}"
            )
            clickTimeMs = 0L
        }
    }

    // ───────── UI ─────────
    MainScaffold(
        title = stringResource(selectedTab.titleRes),
        accentColor = getTabAccentColor(selectedTab, isDark),
        selectedTab = selectedTab,
        onSearch = onNavigateToSearch,
        onSettings = onNavigateToSettings,
        onAbout = onNavigateToAbout,
        onDemo = onNavigateToDemo,
        onTabClick = { tab ->
            if (tab != selectedTab) {
                DebugLog.d(DebugTags.DBG_09_BOTTOM_TABS, "tab=${tab.id}, from=${selectedTab.id}")
                DebugLog.i(DebugTags.DBG_12_MAIN_SHELL, "Tab changed: ${tab.id}")
                clickTimeMs = SystemClock.elapsedRealtime()
                selectedTabId = tab.id
            }
        }
    ) { scaffoldPadding ->
        val section = selectedTab.section
        if (section == null) {
            FavoritesContent(
                uiState = uiState,
                scaffoldPadding = scaffoldPadding,
                onToolClick = onNavigateToTool,
                onFavoriteClick = { viewModel.toggleFavorite(it) }
            )
        } else {
            SectionContent(
                section = section,
                favoriteIds = uiState.favoriteIds,
                scaffoldPadding = scaffoldPadding,
                onToolClick = onNavigateToTool,
                onFavoriteClick = { viewModel.toggleFavorite(it) }
            )
        }
    }
}
