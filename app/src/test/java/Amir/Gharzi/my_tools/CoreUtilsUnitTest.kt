// 1.14
// ═══════════════════════════════════
// SECTION: Core Utils Unit Tests
// ═══════════════════════════════════
package Amir.Gharzi.my_tools

import Amir.Gharzi.my_tools.core.util.NumberParser
import Amir.Gharzi.my_tools.core.util.TextNormalizer
import Amir.Gharzi.my_tools.core.util.ToolResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CoreUtilsUnitTest {

    @Test
    fun testTextNormalizer_digitsAndLetters() {
        // Persian digits -> English
        assertEquals("1234567890", TextNormalizer.normalizeDigits("۱۲۳۴۵۶۷۸۹۰"))
        // Arabic digits -> English
        assertEquals("1234567890", TextNormalizer.normalizeDigits("١٢٣٤٥٦٧٨٩٠"))
        // Arabic Yaa and Kaf and ZWNJ -> Persian
        assertEquals("کمک اولیه", TextNormalizer.normalizeText("كمك\u200C اوليه"))
    }

    @Test
    fun testNumberParser_englishPersianArabicSeparators() {
        // English
        assertEquals(12.34, NumberParser.parseDecimal("12.34")!!, 0.001)
        // Persian digits with Persian slash decimal separator ٫
        assertEquals(12.34, NumberParser.parseDecimal("۱۲٫۳۴")!!, 0.001)
        // Arabic digits with comma separator ,
        assertEquals(12.34, NumberParser.parseDecimal("١٢,٣٤")!!, 0.001)
        // Trimming spaces
        assertEquals(100.5, NumberParser.parseDecimal("  ۱۰۰٫۵   ")!!, 0.001)
    }

    @Test
    fun testNumberParser_invalidInputs() {
        assertNull(NumberParser.parseDecimal(""))
        assertNull(NumberParser.parseDecimal("   "))
        assertNull(NumberParser.parseDecimal(null))
        assertNull(NumberParser.parseDecimal("abc"))
        assertNull(NumberParser.parseDecimal("12.34.56"))
    }

    @Test
    fun testToolResult_safeComputeSuccess() {
        val res = ToolResult.safeCompute { 10.0 / 2.0 }
        assertTrue(res is ToolResult.Success)
        assertEquals(5.0, (res as ToolResult.Success).value, 0.001)
    }

    @Test
    fun testToolResult_safeComputeDivideByZero() {
        val res = ToolResult.safeCompute { throw ArithmeticException("/ by zero") }
        assertTrue(res is ToolResult.InvalidInput)
        assertEquals(R.string.error_divide_by_zero, (res as ToolResult.InvalidInput).messageRes)
    }

    @Test
    fun testToolResult_safeComputeInfinityAndNaN() {
        val nanRes = ToolResult.safeCompute { Double.NaN }
        assertTrue(nanRes is ToolResult.InvalidInput)

        val infRes = ToolResult.safeCompute { Double.POSITIVE_INFINITY }
        assertTrue(infRes is ToolResult.InvalidInput)
    }

    @Test
    fun testToolResult_safeComputeUnexpectedException() {
        val res = ToolResult.safeCompute { throw IllegalStateException("Custom error") }
        assertTrue(res is ToolResult.Failure)
        assertEquals("Custom error", (res as ToolResult.Failure).message)
    }
}
