package com.kasthkala.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val KasthKalaColorScheme = darkColorScheme(
    primary              = WoodAmber,
    onPrimary            = BackgroundDark,
    primaryContainer     = WoodDeep,
    onPrimaryContainer   = WoodLight,
    secondary            = WoodGold,
    onSecondary          = BackgroundDark,
    background           = BackgroundDark,
    onBackground         = OnSurfacePrimary,
    surface              = SurfaceDark,
    onSurface            = OnSurfacePrimary,
    surfaceVariant       = CardDark,
    onSurfaceVariant     = OnSurfaceSecondary,
    error                = FavoriteRed,
    outline              = OnSurfaceMuted
)

@Composable
fun KasthKalaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = KasthKalaColorScheme,
        typography  = Typography,
        content     = content
    )
}
