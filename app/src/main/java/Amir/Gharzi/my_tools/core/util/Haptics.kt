// 1.12
// ═══════════════════════════════════
// SECTION: Haptic Feedback Helper
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.util

import android.view.HapticFeedbackConstants
import android.view.View

/**
 * Haptic feedback utility controlled by global setting.
 */
object Haptics {
    var enabled: Boolean = true

    fun performClick(view: View) {
        if (enabled) {
            view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
        }
    }
}
