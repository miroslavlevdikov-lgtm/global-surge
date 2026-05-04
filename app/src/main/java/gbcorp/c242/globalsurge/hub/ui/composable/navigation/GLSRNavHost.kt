package gbcorp.c242.globalsurge.hub.ui.composable.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import gbcorp.c242.globalsurge.hub.ui.composable.screen.bookings.BookingsScreen
import gbcorp.c242.globalsurge.hub.ui.composable.screen.checkout.CheckoutScreen
import gbcorp.c242.globalsurge.hub.ui.composable.screen.onboarding.OnboardingScreen
import gbcorp.c242.globalsurge.hub.ui.composable.screen.portfolio.PortfolioDetailsScreen
import gbcorp.c242.globalsurge.hub.ui.composable.screen.portfolio.PortfolioScreen
import gbcorp.c242.globalsurge.hub.ui.composable.screen.service.ServiceScreen
import gbcorp.c242.globalsurge.hub.ui.composable.screen.servicedetails.ServiceDetailsScreen
import gbcorp.c242.globalsurge.hub.ui.composable.screen.settings.SettingsScreen
import gbcorp.c242.globalsurge.hub.ui.composable.screen.splash.SplashScreen

@Composable
fun GLSRNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = GLSRNavRoute.Splash,
        modifier = modifier,
    ) {
        composable<GLSRNavRoute.Splash> {
            SplashScreen(
                onNavigateToHomeScreen = {
                    navController.navigate(route = GLSRNavRoute.Home) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onNavigateToOnboarding = {
                    navController.navigate(route = GLSRNavRoute.Onboarding) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<GLSRNavRoute.Onboarding> {
            OnboardingScreen(
                onNavigateToHomeScreen = {
                    navController.navigate(route = GLSRNavRoute.Home) {
                        popUpTo(GLSRNavRoute.Onboarding) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<GLSRNavRoute.Home> {
            ServiceScreen(
                onNavigateToServiceDetails = { serviceId: Int ->
                    navController.navigate(
                        route = GLSRNavRoute.ServiceDetails(serviceId = serviceId)
                    )
                },
                onNavigateToArticleDetails = { articleId: Int ->
                    navController.navigate(
                        route = GLSRNavRoute.ArticleDetails(articleId = articleId)
                    )
                }
            )
        }

        composable<GLSRNavRoute.ServiceDetails> { backStackEntry ->
            val serviceDetails: GLSRNavRoute.ServiceDetails = backStackEntry.toRoute()
            ServiceDetailsScreen(
                serviceId = serviceDetails.serviceId,
                onNavigateToCheckout = { serviceId: Int ->
                    navController.navigate(
                        route = GLSRNavRoute.Checkout(serviceId = serviceId)
                    )
                }
            )
        }

        composable<GLSRNavRoute.Checkout> { backStackEntry ->
            val checkout: GLSRNavRoute.Checkout = backStackEntry.toRoute()
            CheckoutScreen(
                serviceId = checkout.serviceId,
                onNavigateToBookingsScreen = {
                    navController.navigate(GLSRNavRoute.Home) {
                        popUpTo(GLSRNavRoute.Home) { inclusive = true }
                    }
                }
            )
        }

        composable<GLSRNavRoute.Bookings> {
            BookingsScreen()
        }

        composable<GLSRNavRoute.Settings> {
            SettingsScreen()
        }

        composable<GLSRNavRoute.Portfolio> {
            PortfolioScreen(
                onNavigateToCaseDetails = { caseId ->
                    navController.navigate(GLSRNavRoute.PortfolioDetails(caseId))
                }
            )
        }

        composable<GLSRNavRoute.PortfolioDetails> { backStackEntry ->
            val details: GLSRNavRoute.PortfolioDetails = backStackEntry.toRoute()
            PortfolioDetailsScreen(caseId = details.caseId)
        }

        composable<GLSRNavRoute.ArticleDetails> { backStackEntry ->
            val articleDetails: GLSRNavRoute.ArticleDetails = backStackEntry.toRoute()
            gbcorp.c242.globalsurge.hub.ui.composable.screen.articledetails.ArticleDetailsScreen(
                articleId = articleDetails.articleId,
            )
        }

    }
}