// 1.18
// ═══════════════════════════════════
// SECTION: Main Top Bar Component
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import Amir.Gharzi.my_tools.BuildConfig
import Amir.Gharzi.my_tools.R
import Amir.Gharzi.my_tools.ui.theme.My_ToolsTheme

/**
 * Top app bar for main section screens (General, Electronics, Mechanics, Computer).
 * Features title on left, action buttons on right, and long click debug demo navigation.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun MainTopBar(
    title: String,
    accentColor: Color,
    onSearch: () -> Unit,
    onSettings: () -> Unit,
    onAbout: () -> Unit,
    onTitleLongClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = accentColor,
                modifier = Modifier.combinedClickable(
                    onClick = {},
                    onLongClick = {
                        if (BuildConfig.DEBUG) {
                            onTitleLongClick()
                        }
                    }
                )
            )
        },
        actions = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onSearch) {
                    Icon(
                        painter = painterResource(R.drawable.ic_search),
                        contentDescription = stringResource(R.string.search),
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
                IconButton(onClick = onSettings) {
                    Icon(
                        painter = painterResource(R.drawable.ic_settings),
                        contentDescription = stringResource(R.string.settings),
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
                IconButton(onClick = onAbout) {
                    Icon(
                        painter = painterResource(R.drawable.ic_info),
                        contentDescription = stringResource(R.string.about),
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background
        ),
        modifier = modifier
    )
}

// ───────── Previews ─────────

@Preview(name = "MainTopBar Light", showBackground = true)
@Composable
private fun MainTopBarLightPreview() {
    My_ToolsTheme(darkTheme = false) {
        MainTopBar(
            title = stringResource(R.string.section_general),
            accentColor = MaterialTheme.colorScheme.primary,
            onSearch = {},
            onSettings = {},
            onAbout = {},
            onTitleLongClick = {}
        )
    }
}

@Preview(name = "MainTopBar Dark", showBackground = true)
@Composable
private fun MainTopBarDarkPreview() {
    My_ToolsTheme(darkTheme = true) {
        MainTopBar(
            title = stringResource(R.string.section_general),
            accentColor = MaterialTheme.colorScheme.primary,
            onSearch = {},
            onSettings = {},
            onAbout = {},
            onTitleLongClick = {}
        )
    }
}
