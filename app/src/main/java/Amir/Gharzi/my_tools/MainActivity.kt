// 1.2 & 1.4 & 1.5 & 1.13
// ═══════════════════════════════════
// SECTION: Main Activity Entry Point
// ═══════════════════════════════════
package Amir.Gharzi.my_tools

import android.os.Bundle
import android.os.SystemClock
import android.view.ViewTreeObserver
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.rememberNavController
import Amir.Gharzi.my_tools.core.debug.DebugLog
import Amir.Gharzi.my_tools.core.debug.DebugTags
import Amir.Gharzi.my_tools.core.navigation.AppNavHost
import Amir.Gharzi.my_tools.ui.theme.My_ToolsTheme

/**
 * Main Activity of the My_Tools application.
 * Installs splash screen, configures edge-to-edge, layout direction (LTR), and sets up Navigation.
 */
class MainActivity : ComponentActivity() {

    private var startTimeMs: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        startTimeMs = SystemClock.elapsedRealtime()
        installSplashScreen()
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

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
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                    val navController = rememberNavController()
                    AppNavHost(navController = navController)
                }
            }
        }
    }
}
