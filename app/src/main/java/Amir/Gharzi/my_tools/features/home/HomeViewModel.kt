// 1.6 & 1.9 & 1.10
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
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel managing state for the HomeScreen (favorites, recents, section tool counts).
 */
class HomeViewModel(
    private val appPreferences: AppPreferences
) : ViewModel() {

    val favorites: StateFlow<List<ToolItem>> = appPreferences.favoritesFlow
        .map { favoriteIds ->
            favoriteIds.mapNotNull { ToolRegistry.getToolById(it) }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val recents: StateFlow<List<ToolItem>> = appPreferences.recentsFlow
        .map { recentIds ->
            recentIds.mapNotNull { ToolRegistry.getToolById(it) }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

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
