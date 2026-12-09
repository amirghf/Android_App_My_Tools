// 1.5
// ═══════════════════════════════════
// SECTION: Navigation Routes Constants
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.navigation

/**
 * Route definitions for navigation graph.
 */
object Routes {
    const val HOME = "home"
    const val SECTION = "section/{sectionId}"
    const val TOOL = "tool/{toolId}"
    const val SEARCH = "search"
    const val SETTINGS = "settings"
    const val ABOUT = "about"
    const val DEMO = "demo"

    fun buildSectionRoute(sectionId: String): String = "section/$sectionId"
    fun buildToolRoute(toolId: String): String = "tool/$toolId"
}
