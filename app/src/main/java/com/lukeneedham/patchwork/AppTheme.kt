package com.lukeneedham.patchwork

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.font.FontFamily
import com.lukeneedham.common.ui.DebugTheme

private val LocalAppTheme = staticCompositionLocalOf<AppThemeValues> { error("No AppTheme provided") }

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalAppTheme provides AppThemeValues(
            colors = DarkColors,
            typefaces = AppThemeValues.Typefaces(body = FontFamily.Default),
        ),
        content = content,
    )
}

object AppTheme {
    val current: AppThemeValues @Composable get() = LocalAppTheme.current
}

/** How the shared library's pages (debug, logs, crashes) look, so they match the app. The library names its colours for Material slots, the app does not: this is the one place that translates. */
fun AppThemeValues.toDebugTheme() = DebugTheme(
    background = colors.background,
    onBackground = colors.text,
    surface = colors.card.background,
    onSurface = colors.card.text,
    primary = colors.accent.background,
    onPrimary = colors.accent.text,
    outline = colors.border,
    error = colors.status.failed,
    warning = colors.status.warning,
    fontFamily = typefaces.body,
)
