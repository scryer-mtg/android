package se.fzy.scryer_mtg.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.MutableStateFlow

val LocalThemeColors = compositionLocalOf { MutableStateFlow(ThemeColors.Default) }

@Composable
fun ScryerTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val themeColors by LocalThemeColors.current.collectAsStateWithLifecycle()
    val colorScheme =
        remember(themeColors) {
            if (darkTheme)
                darkColorScheme(primary = themeColors.primary, tertiary = themeColors.accent)
            else lightColorScheme(primary = themeColors.primary, tertiary = themeColors.accent)
        }

    MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
