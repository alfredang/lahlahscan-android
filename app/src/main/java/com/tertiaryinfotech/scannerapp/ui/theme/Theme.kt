package com.tertiaryinfotech.scannerapp.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.tertiaryinfotech.scannerapp.settings.Appearance

/**
 * The brand ember, for fills (buttons, logo ring), the same in light and dark. Ember *text* uses
 * `colorScheme.primary`, a deeper shade that stays readable at small sizes.
 */
val Ember = Color(0xFFE8743B)

private val Paper = Color(0xFFF3F1EB)
private val Ink = Color(0xFF1C1B19)

/** The LahLah family look (mirrors the iOS Theme): warm paper, dark ink, white cards, one ember accent. */
private val LightColors = lightColorScheme(
    primary = Color(0xFFB24A18),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF8DDCF),
    onPrimaryContainer = Color(0xFF5E2408),
    secondary = Color(0xFFB24A18),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF8DDCF),
    onSecondaryContainer = Color(0xFF5E2408),
    background = Paper,
    onBackground = Ink,
    surface = Paper,
    onSurface = Ink,
    surfaceVariant = Color(0xFFE9E5DA),
    onSurfaceVariant = Color(0xFF6B6961),
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color.White,
    surfaceContainer = Color.White,
    surfaceContainerHigh = Color.White,
    surfaceContainerHighest = Color(0xFFE9E5DA),
    surfaceTint = Color.Transparent,
    outline = Color(0xFF8A867B),
    outlineVariant = Color(0xFFDFDACE)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFF2935F),
    onPrimary = Ink,
    primaryContainer = Color(0xFF5E2F18),
    onPrimaryContainer = Color(0xFFFBE0D2),
    secondary = Color(0xFFF2935F),
    onSecondary = Ink,
    secondaryContainer = Color(0xFF5E2F18),
    onSecondaryContainer = Color(0xFFFBE0D2),
    background = Ink,
    onBackground = Paper,
    surface = Ink,
    onSurface = Paper,
    surfaceVariant = Color(0xFF262522),
    onSurfaceVariant = Color(0xFFB3AFA5),
    surfaceContainerLowest = Ink,
    surfaceContainerLow = Color(0xFF262522),
    surfaceContainer = Color(0xFF2D2B28),
    surfaceContainerHigh = Color(0xFF33312D),
    surfaceContainerHighest = Color(0xFF45423C),
    surfaceTint = Color.Transparent,
    outline = Color(0xFF8F8B80),
    outlineVariant = Color(0xFF45423C)
)

/** Filled buttons are brand ember with white text in both themes. */
@Composable
fun emberButtonColors(): ButtonColors =
    ButtonDefaults.buttonColors(containerColor = Ember, contentColor = Color.White)

@Composable
fun LahLahScanTheme(appearance: Appearance, content: @Composable () -> Unit) {
    val dark = when (appearance) {
        Appearance.LIGHT -> false
        Appearance.DARK -> true
        Appearance.SYSTEM -> isSystemInDarkTheme()
    }
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            WindowCompat.getInsetsController((view.context as Activity).window, view).apply {
                isAppearanceLightStatusBars = !dark
                isAppearanceLightNavigationBars = !dark
            }
        }
    }
    MaterialTheme(colorScheme = if (dark) DarkColors else LightColors, content = content)
}
