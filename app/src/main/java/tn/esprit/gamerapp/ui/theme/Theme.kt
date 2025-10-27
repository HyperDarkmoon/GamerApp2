package tn.esprit.gamerapp.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext


private val LightColors = lightColorScheme(
    primary = RedPrimary,
    onPrimary = LightBackground,
    background = LightBackground,
    surface = LightBackground,
    onSurfaceVariant = RedPrimary
)

private val DarkColors = darkColorScheme(
    primary = RedPrimary,
    onPrimary = LightBackground,
    background = DarkBackground,
    surface = DarkBackground,
)


/**
 * App's Material3 theme wrapper.
 *
 * - Chooses between dynamic, dark, and light color schemes.
 * - Provides [MaterialTheme] colors and [Typography] to all nested composables.
 */
@Composable
fun GamerAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        // Prefer dynamic color for Android 12+ devices
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        // Fallback to static dark/light schemes
        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}