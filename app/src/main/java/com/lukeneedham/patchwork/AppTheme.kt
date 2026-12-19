package com.lukeneedham.patchwork

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import com.lukeneedham.common.ui.DebugTheme

/** The app's colours and typeface, from the palette in `MainActivity.kt`. */
@Immutable
data class AppThemeValues(
    val background: Color,
    val textPrimary: Color,
    val card: Color,
    val onCard: Color,
    val accent: Color,
    val onAccent: Color,
    val border: Color,
    val failed: Color,
    val warning: Color,
    val fontFamily: FontFamily,
)

private val LocalAppTheme = staticCompositionLocalOf<AppThemeValues> { error("No AppTheme provided") }

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalAppTheme provides AppThemeValues(
            background = Dark900,
            textPrimary = White,
            card = Surface,
            onCard = White,
            accent = Pink500,
            onAccent = White,
            border = Subtle,
            failed = Color(0xFFFF6B6B),
            warning = Color(0xFFFECE00),
            fontFamily = FontFamily.Default,
        ),
        content = content,
    )
}

object AppTheme {
    val current: AppThemeValues @Composable get() = LocalAppTheme.current
}

/** How the shared library's pages (debug, logs, crashes) look, so they match the app. The library names its colours for Material slots, the app does not: this is the one place that translates. */
fun AppThemeValues.toDebugTheme() = DebugTheme(
    background = background,
    onBackground = textPrimary,
    surface = card,
    onSurface = onCard,
    primary = accent,
    onPrimary = onAccent,
    outline = border,
    error = failed,
    warning = warning,
    fontFamily = fontFamily,
)
