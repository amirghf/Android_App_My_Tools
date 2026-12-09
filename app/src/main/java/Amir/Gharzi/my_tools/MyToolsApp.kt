// 1.10 & 3-P
// ═══════════════════════════════════
// SECTION: Application Entry Point
// ═══════════════════════════════════
package Amir.Gharzi.my_tools

import android.app.Application
import Amir.Gharzi.my_tools.core.data.AppPreferences

/**
 * Application class for My_Tools.
 * Holds global instances such as AppPreferences.
 */
class MyToolsApp : Application() {

    lateinit var appPreferences: AppPreferences
        private set

    override fun onCreate() {
        super.onCreate()
        appPreferences = AppPreferences(this)
    }
}
