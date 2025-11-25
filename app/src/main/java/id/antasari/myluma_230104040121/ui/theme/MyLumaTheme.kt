package id.antasari.myluma_230104040121.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = PastelLavender,
    onPrimary = PastelOnPrimary,
    secondary = PastelPink,
    background = PastelBackground,
    surface = PastelSurface,
    onBackground = Color.Black,
    onSurface = Color.Black
)

@Composable
fun MyLumaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography(),
        content = content
    )
}
