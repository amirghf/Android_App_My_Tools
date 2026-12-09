// 1.18
// ═══════════════════════════════════
// SECTION: Main Scaffold Component
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import Amir.Gharzi.my_tools.core.tools.ToolSection

/**
 * Main scaffold wrapper for top-level section screens.
 * Integrates [MainTopBar] and [BottomSectionBar].
 */
@Composable
fun MainScaffold(
    title: String,
    accentColor: Color,
    selectedSection: ToolSection,
    onSearch: () -> Unit,
    onSettings: () -> Unit,
    onAbout: () -> Unit,
    onDemo: () -> Unit,
    onTabClick: (ToolSection) -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            MainTopBar(
                title = title,
                accentColor = accentColor,
                onSearch = onSearch,
                onSettings = onSettings,
                onAbout = onAbout,
                onTitleLongClick = onDemo
            )
        },
        bottomBar = {
            BottomSectionBar(
                selected = selectedSection,
                onTabClick = onTabClick
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
        content = content
    )
}
