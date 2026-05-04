package gbcorp.c242.globalsurge.hub.ui.composable.approot

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import gbcorp.c242.globalsurge.hub.R
import gbcorp.c242.globalsurge.hub.ui.composable.navigation.GLSRNavHost
import gbcorp.c242.globalsurge.hub.ui.composable.navigation.GLSRNavRoute
import kotlin.reflect.KClass

private val navigationItems: List<BottomNavItem> = listOf(
    BottomNavItem(
        titleRes = R.string.bottom_bar_nav_item_home_title,
        iconRes = R.drawable.house_window_svgrepo_com,
        route = GLSRNavRoute.Home
    ),
    BottomNavItem(
        titleRes = R.string.bottom_bar_nav_item_bookings_title,
        iconRes = R.drawable.calendar_alt_svgrepo_com,
        route = GLSRNavRoute.Bookings
    ),
    BottomNavItem(
        titleRes = R.string.bottom_bar_nav_item_portfolio_title,
        iconRes = R.drawable.book_open_svgrepo_com,
        route = GLSRNavRoute.Portfolio
    ),
    BottomNavItem(
        titleRes = R.string.bottom_bar_nav_item_settings_title,
        iconRes = R.drawable.gear_svgrepo_com,
        route = GLSRNavRoute.Settings
    ),
)

private val topBarHiddenScreens: List<KClass<out GLSRNavRoute>> = listOf(
    GLSRNavRoute.Splash::class,
    GLSRNavRoute.Onboarding::class,
)

private val bottomBarHiddenScreens: List<KClass<out GLSRNavRoute>> = listOf(
    GLSRNavRoute.Splash::class,
    GLSRNavRoute.Onboarding::class,
    GLSRNavRoute.ServiceDetails::class,
    GLSRNavRoute.Checkout::class,
    GLSRNavRoute.ArticleDetails::class,
    GLSRNavRoute.PortfolioDetails::class,
)



@Composable
fun GLSRApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val shouldShowBottomBar = !currentDestination.matchesAnyRoute(bottomBarHiddenScreens)
    val shouldShowTopBar = !currentDestination.matchesAnyRoute(topBarHiddenScreens)

    val onNavigateToRoute = { item: BottomNavItem ->
        navController.navigate(item.route) {
            popUpTo(GLSRNavRoute.Home) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    GLSRAppContent(
        navController = navController,
        currentDestination = currentDestination,
        shouldShowTopBar = shouldShowTopBar,
        shouldShowBottomBar = shouldShowBottomBar,
        onNavigateToRoute = onNavigateToRoute,
        onNavigateBack = { navController.popBackStack() }
    )
}

@Composable
private fun GLSRAppContent(
    navController: NavHostController,
    currentDestination: NavDestination?,
    shouldShowTopBar: Boolean,
    shouldShowBottomBar: Boolean,
    onNavigateToRoute: (BottomNavItem) -> Unit,
    onNavigateBack: () -> Unit,
) {
    Scaffold(
        topBar = {
            Column {
                if (shouldShowTopBar) {
                    GLSRTopBar(
                        currentDestination = currentDestination,
                        onNavigateBack = onNavigateBack,
                    )
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outline,
                        thickness = 1.2.dp
                    )
                }
            }
        },

        bottomBar = {
            if (shouldShowBottomBar) {
                Column {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outline,
                        thickness = 1.2.dp
                    )

                    GLSRBottomBar(
                        currentDestination = currentDestination,
                        navigationItems = navigationItems,
                        onNavigateToRoute = onNavigateToRoute,
                    )
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { paddingValues ->
        GLSRNavHost(
            navController = navController,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
        )
    }
}

fun NavDestination?.matchesAnyRoute(routes: List<KClass<out GLSRNavRoute>>): Boolean {
    return this?.let { destination ->
        routes.any { route -> destination.hasRoute(route) }
    } == true
}