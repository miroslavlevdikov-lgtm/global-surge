package gbcorp.c242.globalsurge.hub.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(

    primary = RoyalBlue,
    onPrimary = SlateCard,
    primaryContainer = RoyalBlueContainer,
    onPrimaryContainer = OnRoyalBlueContainer,

    secondary = SlateVariant,
    onSecondary = InkNavy,
    secondaryContainer = SlateVariant,
    onSecondaryContainer = InkNavy,

    tertiary = SurgeAmber,
    onTertiary = SlateCard,
    tertiaryContainer = SurgeAmberLight,
    onTertiaryContainer = InkNavy,

    background = SlateLight,
    onBackground = InkNavy,

    surface = SlateCard,
    onSurface = InkNavy,
    surfaceVariant = SlateVariant,
    onSurfaceVariant = InkMid,

    outline = Color(0xFFBFC8E0),

    error = AlertRed,
    onError = SlateCard,
    errorContainer = AlertRedLight,
    onErrorContainer = AlertRedDark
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
