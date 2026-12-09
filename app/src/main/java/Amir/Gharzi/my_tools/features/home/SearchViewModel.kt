// 1.8 & 1.20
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
import Amir.Gharzi.my_tools.core.util.LocaleHelper
import Amir.Gharzi.my_tools.core.util.TextNormalizer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * ViewModel handling search state. Titles of both languages (fa and en) and the tool id are searchable.
 */
class SearchViewModel(
    context: Context
) : ViewModel() {

    // Application context only: an Activity context here would leak the Activity
    private val appContext: Context = context.applicationContext

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _results = MutableStateFlow<List<ToolItem>>(emptyList())
    val results: StateFlow<List<ToolItem>> = _results.asStateFlow()

    // ───────── Search index (built once, lazily) ─────────
    private val searchIndex: List<Pair<ToolItem, String>> by lazy { buildSearchIndex() }

    fun onQueryChanged(newQuery: String) {
        _query.value = newQuery
        val trimmed = newQuery.trim()

        if (trimmed.isBlank()) {
            _results.value = emptyList()
            DebugLog.d(DebugTags.DBG_05_SEARCH_QUERY, "Search query cleared")
            return
        }

        val normalizedQuery = TextNormalizer.normalizeText(trimmed)
        val filtered = searchIndex
            .filter { it.second.contains(normalizedQuery) }
            .map { it.first }

        _results.value = filtered
        DebugLog.d(
            DebugTags.DBG_05_SEARCH_QUERY,
            "Search query: '$newQuery' (normalized: '$normalizedQuery') -> ${filtered.size} results found"
        )
    }

    // ········ Helpers ········
    private fun buildSearchIndex(): List<Pair<ToolItem, String>> {
        val faContext = LocaleHelper.localizedContext(appContext, LocaleHelper.LANG_FA)
        val enContext = LocaleHelper.localizedContext(appContext, LocaleHelper.LANG_EN)
        return ToolRegistry.getAllTools().map { tool ->
            val text = listOf(
                faContext.getString(tool.titleRes),
                enContext.getString(tool.titleRes),
                tool.id
            ).joinToString(" ") { TextNormalizer.normalizeText(it) }
            tool to text
        }
    }

    class Factory(private val context: Context) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return SearchViewModel(context) as T
        }
    }
}
