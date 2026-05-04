package gbcorp.c242.globalsurge.hub.ui.composable.approot

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import gbcorp.c242.globalsurge.hub.R
import gbcorp.c242.globalsurge.hub.ui.composable.navigation.GLSRNavRoute
import kotlin.reflect.KClass

private val canNavigateBackRoutes: List<KClass<out GLSRNavRoute>> = listOf(
    GLSRNavRoute.ServiceDetails::class,
    GLSRNavRoute.Checkout::class,
    GLSRNavRoute.ArticleDetails::class,
    GLSRNavRoute.PortfolioDetails::class,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GLSRTopBar(
    currentDestination: NavDestination?,
    onNavigateBack: () -> Unit,
) {
    val canNavigateBack = currentDestination.matchesAnyRoute(canNavigateBackRoutes)

    CenterAlignedTopAppBar(
        title = {
            Text(
                text = getTitle(currentDestination)?.let { stringResource(it) }.orEmpty(),
                style = MaterialTheme.typography.titleLarge,
            )
        },

        modifier = Modifier.shadow(4.dp),

        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Navigate Back",
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    )
                }
            }
        },

        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        ),
    )
}

private fun getTitle(currentDestination: NavDestination?): Int? {
    return when {
        currentDestination == null -> null

        currentDestination.hierarchy.any { it.hasRoute(GLSRNavRoute.Home::class) } -> {
            R.string.top_bar_home_title
        }

        currentDestination.hierarchy.any { it.hasRoute(GLSRNavRoute.ServiceDetails::class) } -> {
            R.string.top_bar_service_details_title
        }

        currentDestination.hierarchy.any { it.hasRoute(GLSRNavRoute.Checkout::class) } -> {
            R.string.top_bar_checkout_title
        }

        currentDestination.hierarchy.any { it.hasRoute(GLSRNavRoute.Bookings::class) } -> {
            R.string.top_bar_bookings_title
        }

        currentDestination.hierarchy.any { it.hasRoute(GLSRNavRoute.ArticleDetails::class) } -> {
            R.string.top_bar_article_details_title
        }

        currentDestination.hierarchy.any { it.hasRoute(GLSRNavRoute.Portfolio::class) } -> {
            R.string.top_bar_portfolio_title
        }

        currentDestination.hierarchy.any { it.hasRoute(GLSRNavRoute.PortfolioDetails::class) } -> {
            R.string.top_bar_portfolio_details_title
        }

        currentDestination.hierarchy.any { it.hasRoute(GLSRNavRoute.Settings::class) } -> {
            R.string.top_bar_settings_title
        }

        else -> null
    }
}
