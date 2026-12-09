// Phase 1 Placeholder
// ═══════════════════════════════════
// SECTION: Settings Placeholder Screen
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.features.settings

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import Amir.Gharzi.my_tools.R
import Amir.Gharzi.my_tools.core.tools.ToolSection
import Amir.Gharzi.my_tools.core.ui.ToolScaffold
import Amir.Gharzi.my_tools.ui.theme.getSectionAccentColor

/**
 * Placeholder screen for Settings (full settings implemented in Phase 2).
 */
@Composable
fun SettingsPlaceholderScreen(
    onBack: () -> Unit
) {
    val isDark = isSystemInDarkTheme()
    val accentColor = getSectionAccentColor(ToolSection.GENERAL, isDark)

    ToolScaffold(
        titleRes = R.string.settings,
        accentColor = accentColor,
        onBack = onBack
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(R.string.placeholder_msg),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}
