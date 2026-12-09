// 1.6 & 1.9 & 1.10 & 1.22
// ═══════════════════════════════════
// SECTION: Home ViewModel
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.features.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import Amir.Gharzi.my_tools.core.data.AppPreferences
import Amir.Gharzi.my_tools.core.tools.ToolItem
import Amir.Gharzi.my_tools.core.tools.ToolRegistry
import Amir.Gharzi.my_tools.core.tools.ToolSection
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * UI state of the shell: favorite ids, favorite tools, recent tools.
 * [isLoaded] is false until DataStore has delivered its first value (avoids an empty-state flash).
 */
data class HomeUiState(
    val favoriteIds: Set<String> = emptySet(),
    val favorites: List<ToolItem> = emptyList(),
    val recents: List<ToolItem> = emptyList(),
    val isLoaded: Boolean = false
)

/**
 * ViewModel managing favorites and recents for the main shell.
 */
class HomeViewModel(
    private val appPreferences: AppPreferences
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = combine(
        appPreferences.favoritesFlow,
        appPreferences.recentsFlow
    ) { favoriteIds, recentIds ->
        HomeUiState(
            favoriteIds = favoriteIds,
            favorites = ToolRegistry.getAllTools().filter { it.id in favoriteIds },
            recents = recentIds.mapNotNull { ToolRegistry.getToolById(it) },
            isLoaded = true
        )
    }.stateIn(viewModelScope, SharingStarted.Eagerly, HomeUiState())

    fun getToolCount(section: ToolSection): Int {
        return ToolRegistry.getToolsForSection(section).size
    }

    fun toggleFavorite(toolId: String) {
        viewModelScope.launch {
            appPreferences.toggleFavorite(toolId)
        }
    }

    class Factory(private val appPreferences: AppPreferences) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HomeViewModel(appPreferences) as T
        }
    }
}
