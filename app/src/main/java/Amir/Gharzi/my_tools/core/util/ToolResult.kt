// 1.14
// ═══════════════════════════════════
// SECTION: Tool Computation Result
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.util

import androidx.annotation.StringRes
import Amir.Gharzi.my_tools.R
import Amir.Gharzi.my_tools.core.debug.DebugLog
import Amir.Gharzi.my_tools.core.debug.DebugTags

/**
 * Result wrapper for tool calculations to handle safety and error reporting.
 */
sealed interface ToolResult<out T> {
    data class Success<out T>(val value: T) : ToolResult<T>
    data class InvalidInput(@param:StringRes val messageRes: Int) : ToolResult<Nothing>
    data class Failure(val message: String) : ToolResult<Nothing>

    companion object {
        /**
         * Safely executes a calculation block, catching divide-by-zero, NaN, Infinity, and exceptions.
         */
        inline fun <T> safeCompute(block: () -> T): ToolResult<T> {
            return try {
                val res = block()
                when (res) {
                    is Double -> {
                        when {
                            res.isNaN() -> {
                                DebugLog.w(DebugTags.DBG_06_INPUT_ERROR, "Calculation resulted in NaN")
                                InvalidInput(R.string.error_invalid_number)
                            }
                            res.isInfinite() -> {
                                DebugLog.w(DebugTags.DBG_06_INPUT_ERROR, "Calculation resulted in Infinity")
                                InvalidInput(R.string.error_number_too_large)
                            }
                            else -> Success(res)
                        }
                    }
                    is Float -> {
                        when {
                            res.isNaN() -> {
                                DebugLog.w(DebugTags.DBG_06_INPUT_ERROR, "Calculation resulted in NaN")
                                InvalidInput(R.string.error_invalid_number)
                            }
                            res.isInfinite() -> {
                                DebugLog.w(DebugTags.DBG_06_INPUT_ERROR, "Calculation resulted in Infinity")
                                InvalidInput(R.string.error_number_too_large)
                            }
                            else -> Success(res)
                        }
                    }
                    else -> Success(res)
                }
            } catch (e: ArithmeticException) {
                DebugLog.w(DebugTags.DBG_06_INPUT_ERROR, "ArithmeticException caught: ${e.message}")
                InvalidInput(R.string.error_divide_by_zero)
            } catch (e: Exception) {
                DebugLog.e(DebugTags.DBG_07_EXCEPTION, "Unexpected exception during calculation: ${e.message}", e)
                Failure(e.localizedMessage ?: "Unknown calculation error")
            }
        }
    }
}
