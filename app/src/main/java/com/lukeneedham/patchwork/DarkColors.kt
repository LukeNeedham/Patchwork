package com.lukeneedham.patchwork

import androidx.compose.ui.graphics.Color

/** The one look of the app: it is dark. */
internal val DarkColors = AppThemeValues.Colors(
    background = Dark900,
    text = White,
    card = AppThemeValues.Colors.Card(
        background = Surface,
        text = White,
    ),
    accent = AppThemeValues.Colors.Accent(
        background = Pink500,
        text = White,
    ),
    border = Subtle,
    status = AppThemeValues.Colors.Status(
        failed = Color(0xFFFF6B6B),
        warning = Color(0xFFFECE00),
    ),
)
