// 1.12
// ═══════════════════════════════════
// SECTION: Components Demo Screen (Debug Only)
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.features.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import Amir.Gharzi.my_tools.R
import Amir.Gharzi.my_tools.core.debug.DebugLog
import Amir.Gharzi.my_tools.core.debug.DebugTags
import Amir.Gharzi.my_tools.core.tools.ToolItem
import Amir.Gharzi.my_tools.core.tools.ToolSection
import Amir.Gharzi.my_tools.core.ui.AppKeypad
import Amir.Gharzi.my_tools.core.ui.NumberField
import Amir.Gharzi.my_tools.core.ui.OptionPicker
import Amir.Gharzi.my_tools.core.ui.ResultCard
import Amir.Gharzi.my_tools.core.ui.ToolCard
import Amir.Gharzi.my_tools.core.ui.ToolScaffold
import Amir.Gharzi.my_tools.ui.theme.getSectionAccentColor

/**
 * Demo screen displaying all shared UI components for testing in Debug builds.
 */
@Composable
fun ComponentsDemoScreen(
    onBack: () -> Unit
) {
    var inputValue by remember { mutableStateOf("12.5") }
    var selectedUnit by remember { mutableStateOf("Meters (m)") }
    var isFavorite by remember { mutableStateOf(true) }

    val options = listOf("Meters (m)", "Kilometers (km)", "Feet (ft)", "Inches (in)", "Yards (yd)")
    val accentColor = getSectionAccentColor(ToolSection.GENERAL, isDark = false)

    ToolScaffold(
        titleRes = R.string.demo_title,
        accentColor = accentColor,
        onBack = onBack
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // NumberField Component
            NumberField(
                value = inputValue,
                onValueChange = { newText ->
                    inputValue = newText
                    DebugLog.d(DebugTags.DBG_08_COMPONENT_DEMO, "NumberField text changed: '$newText'")
                },
                label = "Input Value",
                unit = selectedUnit.take(3)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ResultCard Component
            ResultCard(
                label = "Converted Result",
                value = inputValue,
                unit = selectedUnit
            )

            Spacer(modifier = Modifier.height(16.dp))

            // OptionPicker Component
            OptionPicker(
                selectedOption = selectedUnit,
                options = options,
                onOptionSelected = { unit ->
                    selectedUnit = unit
                    DebugLog.d(DebugTags.DBG_08_COMPONENT_DEMO, "OptionPicker selected: '$unit'")
                },
                label = "Select Unit"
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ToolCard Component
            ToolCard(
                tool = ToolItem("demo_tool", ToolSection.GENERAL, R.string.tool_unit_converter, ready = true),
                isFavorite = isFavorite,
                onToolClick = {
                    DebugLog.d(DebugTags.DBG_08_COMPONENT_DEMO, "ToolCard clicked")
                },
                onFavoriteClick = {
                    isFavorite = !isFavorite
                    DebugLog.d(DebugTags.DBG_08_COMPONENT_DEMO, "ToolCard favorite toggled: $isFavorite")
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // AppKeypad Component
            AppKeypad(
                onDigit = { digit ->
                    inputValue += digit
                    DebugLog.d(DebugTags.DBG_08_COMPONENT_DEMO, "Keypad digit pressed: '$digit'")
                },
                onDecimal = {
                    if (!inputValue.contains(".")) {
                        inputValue += "."
                        DebugLog.d(DebugTags.DBG_08_COMPONENT_DEMO, "Keypad decimal pressed")
                    }
                },
                onBackspace = {
                    if (inputValue.isNotEmpty()) {
                        inputValue = inputValue.dropLast(1)
                        DebugLog.d(DebugTags.DBG_08_COMPONENT_DEMO, "Keypad backspace pressed")
                    }
                },
                onClear = {
                    inputValue = ""
                    DebugLog.d(DebugTags.DBG_08_COMPONENT_DEMO, "Keypad clear pressed")
                }
            )
        }
    }
}
