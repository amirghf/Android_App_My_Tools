// 1.8 & 1.14
// ═══════════════════════════════════
// SECTION: Text Normalizer Utility
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.util

/**
 * Utility for normalizing text for search and number parsing.
 * Converts Arabic letters/digits to Persian/English equivalents and strips ZWNJ.
 */
object TextNormalizer {

    /**
     * Normalizes digits from Persian and Arabic to standard ASCII English digits.
     */
    fun normalizeDigits(input: String): String {
        val builder = StringBuilder(input.length)
        for (ch in input) {
            when (ch) {
                in '۰'..'۹' -> builder.append((ch - '۰' + '0'.code).toChar())
                in '٠'..'٩' -> builder.append((ch - '٠' + '0'.code).toChar())
                else -> builder.append(ch)
            }
        }
        return builder.toString()
    }

    /**
     * Normalizes text for search indexing/matching:
     * - Converts Arabic 'ي' to Persian 'ی'
     * - Converts Arabic 'ك' to Persian 'ک'
     * - Removes ZWNJ (\u200C)
     * - Trims and reduces extra whitespace
     */
    fun normalizeText(input: String): String {
        return normalizeDigits(input)
            .replace('ي', 'ی')
            .replace('ك', 'ک')
            .replace("\u200C", "")
            .trim()
            .lowercase()
    }
}
