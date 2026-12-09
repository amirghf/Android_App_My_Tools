// 1.12
// ═══════════════════════════════════
// SECTION: Number Input Field
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.ui

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import Amir.Gharzi.my_tools.core.util.TextNormalizer
import Amir.Gharzi.my_tools.ui.theme.My_ToolsTheme

/**
 * Reusable text field for entering numeric values, displaying unit suffix and error messages.
 */
@Composable
fun NumberField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    unit: String? = null,
    errorText: String? = null,
    readOnly: Boolean = false,
    onFocus: (() -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused = interactionSource.collectIsFocusedAsState().value

    LaunchedEffect(isFocused) {
        if (isFocused && onFocus != null) {
            onFocus()
        }
    }

    Column(modifier = modifier.fillMaxWidth()) {
        OutlinedTextField(
            value = value,
            onValueChange = { newValue ->
                val normalized = TextNormalizer.normalizeDigits(newValue)
                onValueChange(normalized)
            },
            label = { Text(label) },
            trailingIcon = if (!unit.isNullOrBlank()) {
                {
                    Text(
                        text = unit,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(end = 12.dp)
                    )
                }
            } else null,
            isError = !errorText.isNullOrBlank(),
            readOnly = readOnly,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            interactionSource = interactionSource,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth()
        )

        if (!errorText.isNullOrBlank()) {
            ErrorText(text = errorText, modifier = Modifier.padding(top = 4.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NumberFieldPreviewLight() {
    My_ToolsTheme(darkTheme = false) {
        NumberField(
            value = "12.5",
            onValueChange = {},
            label = "Voltage",
            unit = "V"
        )
    }
}

@Preview(showBackground = true)
@Composable
fun NumberFieldPreviewDark() {
    My_ToolsTheme(darkTheme = true) {
        NumberField(
            value = "100",
            onValueChange = {},
            label = "Resistance",
            unit = "Ω",
            errorText = "Value out of range"
        )
    }
}
