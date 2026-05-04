package gbcorp.c242.globalsurge.hub.ui.composable.navigation

import kotlinx.serialization.Serializable

sealed class GLSRNavRoute {

    @Serializable
    object Splash : GLSRNavRoute()

    @Serializable
    object Onboarding : GLSRNavRoute()

    @Serializable
    object Home : GLSRNavRoute()

    @Serializable
    object Bookings : GLSRNavRoute()

    @Serializable
    object Settings : GLSRNavRoute()

    @Serializable
    object Portfolio : GLSRNavRoute()

    @Serializable
    data class PortfolioDetails(val caseId: Int) : GLSRNavRoute()

    @Serializable
    data class ServiceDetails(val serviceId: Int) : GLSRNavRoute()

    @Serializable
    data class Checkout(val serviceId: Int) : GLSRNavRoute()

    @Serializable
    data class ArticleDetails(val articleId: Int) : GLSRNavRoute()
}