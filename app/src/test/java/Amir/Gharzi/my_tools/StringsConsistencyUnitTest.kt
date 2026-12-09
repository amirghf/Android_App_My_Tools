// 1.26
// ═══════════════════════════════════
// SECTION: Strings Consistency Unit Tests
// ═══════════════════════════════════
package Amir.Gharzi.my_tools

import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.File

/**
 * Makes sure the Persian (default) and English string files contain exactly the same keys.
 */
class StringsConsistencyUnitTest {

    private fun keysOf(path: String): Set<String> {
        val text = File(path).readText(Charsets.UTF_8)
        return Regex("<string\\s+name=\"([^\"]+)\"").findAll(text).map { it.groupValues[1] }.toSet()
    }

    @Test
    fun persianAndEnglishStrings_haveSameKeys() {
        val fa = keysOf("src/main/res/values/strings.xml")
        val en = keysOf("src/main/res/values-en/strings.xml")
        assertEquals("Missing in English: ${fa - en}", emptySet<String>(), fa - en)
        assertEquals("Missing in Persian: ${en - fa}", emptySet<String>(), en - fa)
    }
}
