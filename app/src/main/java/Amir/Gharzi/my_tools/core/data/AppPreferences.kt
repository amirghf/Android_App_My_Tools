// 1.10
// ═══════════════════════════════════
// SECTION: App Preferences DataStore
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import Amir.Gharzi.my_tools.core.debug.DebugLog
import Amir.Gharzi.my_tools.core.debug.DebugTags
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

/**
 * DataStore wrapper for user favorites and recently used tools.
 */
class AppPreferences(private val context: Context) {

    private object Keys {
        val FAVORITES = stringSetPreferencesKey("favorites")
        val RECENTS = stringPreferencesKey("recents")
    }

    /**
     * Flow of favorited tool IDs.
     */
    val favoritesFlow: Flow<Set<String>> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                DebugLog.e(DebugTags.DBG_03_DATASTORE_IO, "Error reading favorites from DataStore", exception)
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            val set = preferences[Keys.FAVORITES] ?: emptySet()
            DebugLog.v(DebugTags.DBG_03_DATASTORE_IO, "Read favorites: count=${set.size}")
            set
        }

    /**
     * Flow of recently used tool IDs (ordered newest first, max 8).
     */
    val recentsFlow: Flow<List<String>> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                DebugLog.e(DebugTags.DBG_03_DATASTORE_IO, "Error reading recents from DataStore", exception)
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            val raw = preferences[Keys.RECENTS] ?: ""
            val list = if (raw.isBlank()) emptyList() else raw.split(",").filter { it.isNotBlank() }
            DebugLog.v(DebugTags.DBG_03_DATASTORE_IO, "Read recents: count=${list.size}")
            list
        }

    /**
     * Toggles favorite status for a tool ID.
     */
    suspend fun toggleFavorite(toolId: String) {
        context.dataStore.edit { preferences ->
            val current = preferences[Keys.FAVORITES] ?: emptySet()
            val updated = if (current.contains(toolId)) {
                current - toolId
            } else {
                current + toolId
            }
            preferences[Keys.FAVORITES] = updated
            DebugLog.v(DebugTags.DBG_03_DATASTORE_IO, "Toggled favorite '$toolId', new count=${updated.size}")
        }
    }

    /**
     * Adds a tool ID to recents list (max 8, no duplicates, newest first).
     */
    suspend fun addRecent(toolId: String) {
        context.dataStore.edit { preferences ->
            val raw = preferences[Keys.RECENTS] ?: ""
            val current = if (raw.isBlank()) emptyList() else raw.split(",").filter { it.isNotBlank() }
            val updated = (listOf(toolId) + (current - toolId)).take(8)
            preferences[Keys.RECENTS] = updated.joinToString(",")
            DebugLog.v(DebugTags.DBG_03_DATASTORE_IO, "Added recent '$toolId', new size=${updated.size}")
        }
    }

    /**
     * Clears recently used tools history.
     */
    suspend fun clearHistory() {
        context.dataStore.edit { preferences ->
            preferences[Keys.RECENTS] = ""
            DebugLog.v(DebugTags.DBG_03_DATASTORE_IO, "Cleared history recents")
        }
    }
}
