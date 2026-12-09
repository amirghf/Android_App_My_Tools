// 1.13
// ═══════════════════════════════════
// SECTION: Debug Logger
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.debug

import android.util.Log
import Amir.Gharzi.my_tools.BuildConfig

/**
 * Utility for logging debug messages safely.
 * Logs are only outputted when BuildConfig.DEBUG is true.
 */
object DebugLog {

    fun v(tag: String, message: String) {
        if (BuildConfig.DEBUG) {
            Log.v(tag, message)
        }
    }

    fun d(tag: String, message: String) {
        if (BuildConfig.DEBUG) {
            Log.d(tag, message)
        }
    }

    fun i(tag: String, message: String) {
        if (BuildConfig.DEBUG) {
            Log.i(tag, message)
        }
    }

    fun w(tag: String, message: String) {
        if (BuildConfig.DEBUG) {
            Log.w(tag, message)
        }
    }

    fun e(tag: String, message: String, throwable: Throwable? = null) {
        if (BuildConfig.DEBUG) {
            if (throwable != null) {
                Log.e(tag, message, throwable)
            } else {
                Log.e(tag, message)
            }
        }
    }
}
