package com.lukeneedham.patchwork

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily

/**
 * What the theme holds, in groups: the [colors] and the [typefaces]. Read with `AppTheme.current`, so a colour is
 * `AppTheme.current.colors.background` and a typeface `AppTheme.current.typefaces.body`. No text styles: each composable sets its own size.
 */
@Immutable
data class AppThemeValues(
    val colors: Colors,
    val typefaces: Typefaces,
) {
    /**
     * Every colour the app uses, read as `AppTheme.current.colors`, from the palette in `MainActivity.kt`. A colour is named for what it is used
     * for, never for a Material slot: add a name when a colour has a new meaning.
     */
    @Immutable
    data class Colors(
        val background: Color,
        val text: Color,
        val card: Card,
        val accent: Accent,
        val border: Color,
        val status: Status,
    ) {
        @Immutable
        data class Card(
            val background: Color,
            val text: Color,
        )

        @Immutable
        data class Accent(
            val background: Color,
            val text: Color,
        )

        @Immutable
        data class Status(
            val failed: Color,
            val warning: Color,
        )
    }

    /** Every typeface the app uses, read as `AppTheme.current.typefaces`. A typeface is named for what it is used for, without `font` or `family`. */
    @Immutable
    data class Typefaces(
        /** All text. */
        val body: FontFamily,
    )
}
