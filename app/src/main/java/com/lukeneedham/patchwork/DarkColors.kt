package com.lukeneedham.patchwork

import androidx.compose.ui.graphics.Color

/** The one look of the app: it is dark. */
internal val DarkColors = AppThemeValues.Colors(
    background = Dark900,
    textPrimary = White,
    card = Surface,
    onCard = White,
    accent = Pink500,
    onAccent = White,
    border = Subtle,
    failed = Color(0xFFFF6B6B),
    warning = Color(0xFFFECE00),
)
