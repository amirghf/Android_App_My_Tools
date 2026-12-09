// 1.2 & 1.4 & 1.5 & 1.13 & 1.15 & 1.17 & 1.20
// ═══════════════════════════════════
// SECTION: Main Activity Entry Point
// ═══════════════════════════════════
package Amir.Gharzi.my_tools

import android.content.Context
import android.os.Bundle
import android.os.SystemClock
import android.view.ViewTreeObserver
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.rememberNavController
import Amir.Gharzi.my_tools.core.debug.DebugLog
import Amir.Gharzi.my_tools.core.debug.DebugTags
import Amir.Gharzi.my_tools.core.navigation.AppNavHost
import Amir.Gharzi.my_tools.core.util.LocaleHelper
import Amir.Gharzi.my_tools.ui.theme.My_ToolsTheme

/**
 * Main Activity of the My_Tools application.
 * Installs splash screen, forces the app language, configures edge-to-edge and LTR layout.
 */
class MainActivity : ComponentActivity() {

    private var startTimeMs: Long = 0

    // 1.20
    // ───────── Forced app language ─────────
    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(LocaleHelper.wrap(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        startTimeMs = SystemClock.elapsedRealtime()
        installSplashScreen()
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // 1.17
        // ───────── Locale Info Log ─────────
        val activeLang = resources.configuration.locales[0].language
        val appName = getString(R.string.app_name)
        DebugLog.i(
            DebugTags.DBG_11_LOCALE_INFO,
            "lang=$activeLang, appName=$appName"
        )

        // Measure time until first frame is rendered
        window.decorView.viewTreeObserver.addOnDrawListener(object : ViewTreeObserver.OnDrawListener {
            private var drawn = false

            override fun onDraw() {
                if (!drawn) {
                    drawn = true
                    val durationMs = SystemClock.elapsedRealtime() - startTimeMs
                    DebugLog.i(
                        DebugTags.DBG_01_APP_START,
                        "App launch completed from onCreate to first frame in ${durationMs}ms"
                    )
                }
            }
        })

        setContent {
            My_ToolsTheme {
                // 1.15
                // ───────── System Bars Log ─────────
                val isDark = isSystemInDarkTheme()
                val density = LocalDensity.current
                val statusBarTopPx = WindowInsets.statusBars.getTop(density)
                val navBarBottomPx = WindowInsets.navigationBars.getBottom(density)

                LaunchedEffect(Unit) {
                    DebugLog.i(
                        DebugTags.DBG_10_SYSTEM_BARS,
                        "isDark=$isDark, statusBarTop=${statusBarTopPx}px, navBarBottom=${navBarBottomPx}px"
                    )
                }

                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    val navController = rememberNavController()
                    AppNavHost(navController = navController)
                }
            }
        }
    }
}
