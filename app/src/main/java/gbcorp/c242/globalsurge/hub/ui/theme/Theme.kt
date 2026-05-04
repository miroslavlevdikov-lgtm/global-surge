package gbcorp.c242.globalsurge.hub.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(

    primary = Black,
    onPrimary = White,
    primaryContainer = DarkGrayContainer,
    onPrimaryContainer = LightGrayContainer,

    secondary = OffWhite,
    onSecondary = Charcoal,
    secondaryContainer = LightGrayContainer,
    onSecondaryContainer = Charcoal,

    tertiary = Gold,
    onTertiary = White,
    tertiaryContainer = LightGold,
    onTertiaryContainer = ErrorDark,

    background = White,
    onBackground = Charcoal,

    surface = White,
    onSurface = Charcoal,
    surfaceVariant = SoftGray,
    onSurfaceVariant = MediumGray,

    outline = LightGray,

    error = ErrorRed,
    onError = White,
    errorContainer = ErrorLight,
    onErrorContainer = ErrorDark
)

@Composable
fun GLSRTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}