// 1.5 & 1.7 & 1.10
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
import androidx.compose.runtime.rememberCoroutineScope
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
import Amir.Gharzi.my_tools.features.home.HomeScreen
import Amir.Gharzi.my_tools.features.home.HomeViewModel
import Amir.Gharzi.my_tools.features.home.SearchScreen
import Amir.Gharzi.my_tools.features.home.SearchViewModel
import Amir.Gharzi.my_tools.features.home.SectionScreen
import Amir.Gharzi.my_tools.features.placeholder.ToolPlaceholderScreen
import Amir.Gharzi.my_tools.features.settings.SettingsPlaceholderScreen
import kotlinx.coroutines.launch

/**
 * Main navigation host defining routes, screen composables, and transitions.
 */
@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val app = context.applicationContext as MyToolsApp
    val coroutineScope = rememberCoroutineScope()

    val homeViewModel: HomeViewModel = viewModel(
        factory = HomeViewModel.Factory(app.appPreferences)
    )
    val searchViewModel: SearchViewModel = viewModel(
        factory = SearchViewModel.Factory(context)
    )

    val startRoute = Routes.buildSectionRoute("general")

    LaunchedEffect(Unit) {
        DebugLog.i(
            DebugTags.DBG_12_MAIN_SHELL,
            "Start destination: $startRoute"
        )
    }

    NavHost(
        navController = navController,
        startDestination = startRoute,
        modifier = modifier,
        enterTransition = {
            fadeIn(animationSpec = tween(250)) + slideInHorizontally(
                animationSpec = tween(250),
                initialOffsetX = { it / 4 }
            )
        },
        exitTransition = {
            fadeOut(animationSpec = tween(250)) + slideOutHorizontally(
                animationSpec = tween(250),
                targetOffsetX = { -it / 4 }
            )
        },
        popEnterTransition = {
            fadeIn(animationSpec = tween(250)) + slideInHorizontally(
                animationSpec = tween(250),
                initialOffsetX = { -it / 4 }
            )
        },
        popExitTransition = {
            fadeOut(animationSpec = tween(250)) + slideOutHorizontally(
                animationSpec = tween(250),
                targetOffsetX = { it / 4 }
            )
        }
    ) {
        // 1.18
        // ── Legacy Home Screen ── (No longer the start destination as of 1.18)
        composable(Routes.HOME) {
            DebugLog.d(DebugTags.DBG_02_NAV_ROUTE, "Navigated to route: ${Routes.HOME}")
            HomeScreen(
                viewModel = homeViewModel,
                onNavigateToSection = { sectionId ->
                    navController.navigate(Routes.buildSectionRoute(sectionId))
                },
                onNavigateToTool = { toolId ->
                    navController.navigate(Routes.buildToolRoute(toolId))
                },
                onNavigateToSearch = { navController.navigate(Routes.SEARCH) },
                onNavigateToSettings = { navController.navigate(Routes.SETTINGS) },
                onNavigateToAbout = { navController.navigate(Routes.ABOUT) },
                onNavigateToDemo = { navController.navigate(Routes.DEMO) },
                onTabClick = { section ->
                    val currentRoute = navController.currentDestination?.route ?: Routes.HOME
                    DebugLog.d(
                        DebugTags.DBG_09_BOTTOM_TABS,
                        "tab=${section.id}, from=$currentRoute"
                    )
                    DebugLog.i(
                        DebugTags.DBG_12_MAIN_SHELL,
                        "Tab changed: ${section.id}"
                    )
                    navController.navigate(Routes.buildSectionRoute(section.id)) {
                        popUpTo(Routes.buildSectionRoute("general")) { inclusive = false }
                        launchSingleTop = true
                    }
                }
            )
        }

        // ── Section Tools List Screen ──
        composable(
            route = Routes.SECTION,
            arguments = listOf(navArgument("sectionId") { type = NavType.StringType })
        ) { backStackEntry ->
            val sectionId = backStackEntry.arguments?.getString("sectionId") ?: "general"
            DebugLog.d(DebugTags.DBG_02_NAV_ROUTE, "Navigated to section route: $sectionId")

            SectionScreen(
                sectionId = sectionId,
                viewModel = homeViewModel,
                onNavigateToTool = { toolId ->
                    navController.navigate(Routes.buildToolRoute(toolId))
                },
                onNavigateToSearch = { navController.navigate(Routes.SEARCH) },
                onNavigateToSettings = { navController.navigate(Routes.SETTINGS) },
                onNavigateToAbout = { navController.navigate(Routes.ABOUT) },
                onNavigateToDemo = { navController.navigate(Routes.DEMO) },
                onTabClick = { section ->
                    val currentRoute = navController.currentDestination?.route ?: Routes.SECTION
                    DebugLog.d(
                        DebugTags.DBG_09_BOTTOM_TABS,
                        "tab=${section.id}, from=$currentRoute"
                    )
                    DebugLog.i(
                        DebugTags.DBG_12_MAIN_SHELL,
                        "Tab changed: ${section.id}"
                    )
                    navController.navigate(Routes.buildSectionRoute(section.id)) {
                        popUpTo(Routes.buildSectionRoute("general")) { inclusive = false }
                        launchSingleTop = true
                    }
                }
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
                    coroutineScope.launch {
                        app.appPreferences.addRecent(toolId)
                    }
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
                navController.popBackStack()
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
