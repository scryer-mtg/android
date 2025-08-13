package se.fzy.scryer_mtg.ui.theme

import androidx.compose.ui.graphics.Color

data class ThemeColors(val primary: Color, val accent: Color) {
    companion object {
        val Default = ThemeColors(Grape500, Orange500)
    }
}
