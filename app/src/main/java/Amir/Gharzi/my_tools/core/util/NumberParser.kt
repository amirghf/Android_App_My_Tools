// 1.14
// ═══════════════════════════════════
// SECTION: Number Parser Utility
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.util

import Amir.Gharzi.my_tools.core.debug.DebugLog
import Amir.Gharzi.my_tools.core.debug.DebugTags

/**
 * Robust parser for decimal numbers in inputs.
 */
object NumberParser {

    /**
     * Parses a string input into a Double.
     * Supports Persian, Arabic, and English digits, as well as '.', '٫' and ',' decimal separators.
     * Rejects empty string, invalid format, NaN, and Infinities.
     */
    fun parseDecimal(text: String?): Double? {
        if (text.isNullOrBlank()) {
            DebugLog.w(DebugTags.DBG_06_INPUT_ERROR, "Empty or null input provided for number parsing")
            return null
        }

        val cleaned = TextNormalizer.normalizeDigits(text.trim())
            .replace('٫', '.')
            .replace(',', '.')

        val value = cleaned.toDoubleOrNull()
        if (value == null || value.isNaN() || value.isInfinite()) {
            DebugLog.w(DebugTags.DBG_06_INPUT_ERROR, "Invalid decimal number input: '$text' (cleaned: '$cleaned')")
            return null
        }

        return value
    }
}
