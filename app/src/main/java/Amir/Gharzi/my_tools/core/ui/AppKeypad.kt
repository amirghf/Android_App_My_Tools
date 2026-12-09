// 1.12
// ═══════════════════════════════════
// SECTION: Custom Keypad Component
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import Amir.Gharzi.my_tools.core.util.Haptics
import Amir.Gharzi.my_tools.ui.theme.My_ToolsTheme

/**
 * Custom numeric keypad grid with touch targets >= 48dp and haptic feedback.
 */
@Composable
fun AppKeypad(
    onDigit: (String) -> Unit,
    onDecimal: () -> Unit,
    onBackspace: () -> Unit,
    onClear: () -> Unit,
    modifier: Modifier = Modifier
) {
    val view = LocalView.current

    val keyRows = listOf(
        listOf("7", "8", "9"),
        listOf("4", "5", "6"),
        listOf("1", "2", "3"),
        listOf(".", "0", "⌫")
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Clear Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            OutlinedButton(
                onClick = {
                    Haptics.performClick(view)
                    onClear()
                },
                modifier = Modifier
                    .height(48.dp)
                    .padding(horizontal = 4.dp),
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = "C",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.error
                )
            }
        }

        // Keypad Grid
        for (row in keyRows) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (key in row) {
                    KeypadButton(
                        key = key,
                        onClick = {
                            Haptics.performClick(view)
                            when (key) {
                                "." -> onDecimal()
                                "⌫" -> onBackspace()
                                else -> onDigit(key)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun RowScope.KeypadButton(
    key: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .weight(1f)
            .height(54.dp),
        shape = MaterialTheme.shapes.medium,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurface
        )
    ) {
        Text(
            text = key,
            style = MaterialTheme.typography.titleLarge.copy(
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AppKeypadPreviewLight() {
    My_ToolsTheme(darkTheme = false) {
        AppKeypad(onDigit = {}, onDecimal = {}, onBackspace = {}, onClear = {})
    }
}

@Preview(showBackground = true)
@Composable
fun AppKeypadPreviewDark() {
    My_ToolsTheme(darkTheme = true) {
        AppKeypad(onDigit = {}, onDecimal = {}, onBackspace = {}, onClear = {})
    }
}
