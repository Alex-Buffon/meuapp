package com.example.caxiastemturismo.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Paleta para o tema escuro - com cards escuros
private val DarkColorScheme = darkColorScheme(
    primary = TealPrimary,
    secondary = AmberAccent,
    background = DarkBackground,       // Fundo geral escuro
    surface = DarkSurfaceColor,             // Superfície dos cartões no modo escuro
    onPrimary = White,
    onSecondary = Black,
    onBackground = White,
    onSurface = White,          // Texto no cartão: branco
)

// Paleta para o tema claro
private val LightColorScheme = lightColorScheme(
    primary = TealPrimary,
    secondary = AmberAccent,
    background = AppBackground,
    surface = SurfaceColor,
    onPrimary = White,
    onSecondary = Black,
    onBackground = TextColor,
    onSurface = TextColor,
)

@Suppress("DEPRECATION")
@Composable
fun CaxiasTemTurismoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            @Suppress("DEPRECATION")
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}