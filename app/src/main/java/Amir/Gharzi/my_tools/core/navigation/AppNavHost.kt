// 1.5 & 1.7 & 1.10 & 1.21
// ═══════════════════════════════════
// SECTION: Application Navigation Graph
// ═══════════════════════════════════
package Amir.Gharzi.my_tools.core.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import Amir.Gharzi.my_tools.BuildConfig
import Amir.Gharzi.my_tools.MyToolsApp
import Amir.Gharzi.my_tools.core.debug.DebugLog
import Amir.Gharzi.my_tools.core.debug.DebugTags
import Amir.Gharzi.my_tools.core.tools.ToolRegistry
import Amir.Gharzi.my_tools.features.about.AboutPlaceholderScreen
import Amir.Gharzi.my_tools.features.home.ComponentsDemoScreen
import Amir.Gharzi.my_tools.features.home.HomeViewModel
import Amir.Gharzi.my_tools.features.home.MainShell
import Amir.Gharzi.my_tools.features.home.SearchScreen
import Amir.Gharzi.my_tools.features.home.SearchViewModel
import Amir.Gharzi.my_tools.features.placeholder.ToolPlaceholderScreen
import Amir.Gharzi.my_tools.features.settings.SettingsPlaceholderScreen

// Duration of screen transitions in milliseconds (must stay below 300)
private const val NAV_ANIM_MS = 200

/**
 * Main navigation host: the tab shell, tools, search, settings, about and (debug) demo.
 */
@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val app = context.applicationContext as MyToolsApp

    val homeViewModel: HomeViewModel = viewModel(
        factory = HomeViewModel.Factory(app.appPreferences)
    )
    val searchViewModel: SearchViewModel = viewModel(
        factory = SearchViewModel.Factory(context.applicationContext)
    )

    LaunchedEffect(Unit) {
        DebugLog.i(
            DebugTags.DBG_12_MAIN_SHELL,
            "Start destination: ${Routes.MAIN}"
        )
    }

    NavHost(
        navController = navController,
        startDestination = Routes.MAIN,
        modifier = modifier,
        enterTransition = {
            fadeIn(animationSpec = tween(NAV_ANIM_MS)) + slideInHorizontally(
                animationSpec = tween(NAV_ANIM_MS),
                initialOffsetX = { it / 4 }
            )
        },
        exitTransition = {
            fadeOut(animationSpec = tween(NAV_ANIM_MS)) + slideOutHorizontally(
                animationSpec = tween(NAV_ANIM_MS),
                targetOffsetX = { -it / 4 }
            )
        },
        popEnterTransition = {
            fadeIn(animationSpec = tween(NAV_ANIM_MS)) + slideInHorizontally(
                animationSpec = tween(NAV_ANIM_MS),
                initialOffsetX = { -it / 4 }
            )
        },
        popExitTransition = {
            fadeOut(animationSpec = tween(NAV_ANIM_MS)) + slideOutHorizontally(
                animationSpec = tween(NAV_ANIM_MS),
                targetOffsetX = { it / 4 }
            )
        }
    ) {
        // ── Main Shell (all five tabs) ──
        composable(Routes.MAIN) {
            DebugLog.d(DebugTags.DBG_02_NAV_ROUTE, "Navigated to route: ${Routes.MAIN}")
            MainShell(
                viewModel = homeViewModel,
                onNavigateToTool = { toolId ->
                    navController.navigate(Routes.buildToolRoute(toolId))
                },
                onNavigateToSearch = { navController.navigate(Routes.SEARCH) },
                onNavigateToSettings = { navController.navigate(Routes.SETTINGS) },
                onNavigateToAbout = { navController.navigate(Routes.ABOUT) },
                onNavigateToDemo = { navController.navigate(Routes.DEMO) }
            )
        }

        // ── Individual Tool Screen ──
        composable(
            route = Routes.TOOL,
            arguments = listOf(navArgument("toolId") { type = NavType.StringType })
        ) { backStackEntry ->
            val toolId = backStackEntry.arguments?.getString("toolId") ?: ""
            DebugLog.d(DebugTags.DBG_02_NAV_ROUTE, "Navigated to tool route: $toolId")

            val tool = ToolRegistry.getToolById(toolId)

            LaunchedEffect(toolId) {
                if (toolId.isNotBlank()) {
                    app.appPreferences.addRecent(toolId)
                }
            }

            if (tool != null) {
                if (tool.ready && tool.content != null) {
                    tool.content.invoke()
                } else {
                    ToolPlaceholderScreen(
                        tool = tool,
                        onBack = { navController.popBackStack() }
                    )
                }
            } else {
                // Unknown tool id: leave the screen (side effect must not run during composition)
                LaunchedEffect(Unit) { navController.popBackStack() }
            }
        }

        // ── Global Search Screen ──
        composable(Routes.SEARCH) {
            DebugLog.d(DebugTags.DBG_02_NAV_ROUTE, "Navigated to route: ${Routes.SEARCH}")
            SearchScreen(
                viewModel = searchViewModel,
                onNavigateToTool = { toolId ->
                    navController.navigate(Routes.buildToolRoute(toolId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        // ── Settings Screen ──
        composable(Routes.SETTINGS) {
            DebugLog.d(DebugTags.DBG_02_NAV_ROUTE, "Navigated to route: ${Routes.SETTINGS}")
            SettingsPlaceholderScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // ── About Screen ──
        composable(Routes.ABOUT) {
            DebugLog.d(DebugTags.DBG_02_NAV_ROUTE, "Navigated to route: ${Routes.ABOUT}")
            AboutPlaceholderScreen(
                onBack = { navController.popBackStack() }
            )
        }

        // ── Debug Components Demo Screen ──
        if (BuildConfig.DEBUG) {
            composable(Routes.DEMO) {
                DebugLog.d(DebugTags.DBG_02_NAV_ROUTE, "Navigated to route: ${Routes.DEMO}")
                ComponentsDemoScreen(
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
