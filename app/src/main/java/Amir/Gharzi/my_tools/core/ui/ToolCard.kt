// 1.7 & 1.9 & 1.12 & 1.23
// ═══════════════════════════════════
// SECTION: Tool Card Component
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import Amir.Gharzi.my_tools.R
import Amir.Gharzi.my_tools.core.tools.ToolItem
import Amir.Gharzi.my_tools.core.tools.ToolSection
import Amir.Gharzi.my_tools.ui.theme.FavoriteStar
import Amir.Gharzi.my_tools.ui.theme.My_ToolsTheme
import Amir.Gharzi.my_tools.ui.theme.getSectionAccentColor

/**
 * Reusable card: section-colored icon, optional 'soon' badge, favorite star and the tool title.
 */
@Composable
fun ToolCard(
    tool: ToolItem,
    isFavorite: Boolean,
    onToolClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accentColor = getSectionAccentColor(tool.section, isSystemInDarkTheme())
    val icon = remember(tool.id) { ToolIcons.get(tool.id) }
    val starScale by animateFloatAsState(targetValue = if (isFavorite) 1.2f else 1.0f, label = "starScale")
    val starColor by animateColorAsState(
        targetValue = if (isFavorite) FavoriteStar else MaterialTheme.colorScheme.outline,
        label = "starColor"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onToolClick() },
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 12.dp, top = 8.dp, end = 4.dp, bottom = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // ───────── Tool icon badge ─────────
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            color = accentColor.copy(alpha = 0.14f),
                            shape = MaterialTheme.shapes.small
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(24.dp)
                    )
                }

                // ········ Badge and favorite star ········
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (!tool.ready) {
                        Box(
                            modifier = Modifier
                                .background(
                                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                                    shape = MaterialTheme.shapes.small
                                )
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.soon),
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }

                    // Default IconButton size keeps the 48dp minimum touch target
                    IconButton(onClick = onFavoriteClick) {
                        Icon(
                            painter = painterResource(
                                if (isFavorite) R.drawable.ic_star_filled else R.drawable.ic_star_outline
                            ),
                            contentDescription = stringResource(R.string.favorites),
                            tint = starColor,
                            modifier = Modifier
                                .size(20.dp)
                                .scale(starScale)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = stringResource(tool.titleRes),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                minLines = 2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(end = 8.dp)
            )
        }
    }
}

// ───────── Previews ─────────

@Preview(showBackground = true)
@Composable
fun ToolCardPreviewLight() {
    My_ToolsTheme(darkTheme = false) {
        ToolCard(
            tool = ToolItem("unit_converter", ToolSection.GENERAL, R.string.tool_unit_converter, ready = false),
            isFavorite = true,
            onToolClick = {},
            onFavoriteClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ToolCardPreviewDark() {
    My_ToolsTheme(darkTheme = true) {
        ToolCard(
            tool = ToolItem("resistor_color", ToolSection.ELECTRONICS, R.string.tool_resistor_color, ready = true),
            isFavorite = false,
            onToolClick = {},
            onFavoriteClick = {}
        )
    }
}
