// 1.5 & 1.21
// ═══════════════════════════════════
// SECTION: Navigation Routes Constants
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.navigation

/**
 * Route definitions for navigation graph.
 * MAIN is the shell with all five tabs (tabs are not routes anymore).
 */
object Routes {
    const val MAIN = "main"
    const val TOOL = "tool/{toolId}"
    const val SEARCH = "search"
    const val SETTINGS = "settings"
    const val ABOUT = "about"
    const val DEMO = "demo"

    fun buildToolRoute(toolId: String): String = "tool/$toolId"
}
