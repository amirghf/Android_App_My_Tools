// 1.7
// ═══════════════════════════════════
// SECTION: Tool Item Model
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.tools

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable

/**
 * Data model representing an individual tool in the system.
 */
data class ToolItem(
    val id: String,
    val section: ToolSection,
    @param:StringRes val titleRes: Int,
    val ready: Boolean = false,
    val content: (@Composable () -> Unit)? = null,
    @param:StringRes val helpTitleRes: Int? = null,
    @param:StringRes val helpTextRes: Int? = null
)
