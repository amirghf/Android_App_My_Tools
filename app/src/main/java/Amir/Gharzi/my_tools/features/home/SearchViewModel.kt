// 1.8
// ═══════════════════════════════════
// SECTION: Search ViewModel
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.features.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import Amir.Gharzi.my_tools.core.debug.DebugLog
import Amir.Gharzi.my_tools.core.debug.DebugTags
import Amir.Gharzi.my_tools.core.tools.ToolItem
import Amir.Gharzi.my_tools.core.tools.ToolRegistry
import Amir.Gharzi.my_tools.core.util.TextNormalizer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel handling search state and title normalization across Persian and English titles.
 */
class SearchViewModel(
    private val context: Context
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _results = MutableStateFlow<List<ToolItem>>(emptyList())
    val results: StateFlow<List<ToolItem>> = _results.asStateFlow()

    fun onQueryChanged(newQuery: String) {
        _query.value = newQuery
        val trimmed = newQuery.trim()

        if (trimmed.isBlank()) {
            _results.value = emptyList()
            DebugLog.d(DebugTags.DBG_05_SEARCH_QUERY, "Search query cleared")
            return
        }

        val normalizedQuery = TextNormalizer.normalizeText(trimmed)
        val allTools = ToolRegistry.getAllTools()

        val filtered = allTools.filter { tool ->
            val titleStr = context.getString(tool.titleRes)
            val normalizedTitle = TextNormalizer.normalizeText(titleStr)
            val normalizedId = TextNormalizer.normalizeText(tool.id)

            normalizedTitle.contains(normalizedQuery) || normalizedId.contains(normalizedQuery)
        }

        _results.value = filtered
        DebugLog.d(
            DebugTags.DBG_05_SEARCH_QUERY,
            "Search query: '$newQuery' (normalized: '$normalizedQuery') -> ${filtered.size} results found"
        )
    }

    class Factory(private val context: Context) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return SearchViewModel(context) as T
        }
    }
}
