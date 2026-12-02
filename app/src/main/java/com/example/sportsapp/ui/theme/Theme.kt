package com.example.sportsapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = VertTerrain,
    onPrimary = SurVertTerrain,
    primaryContainer = VertConteneur,
    onPrimaryContainer = SurVertConteneur,
    secondary = OrangeBallon,
    onSecondary = SurOrangeBallon,
    secondaryContainer = OrangeConteneur,
    onSecondaryContainer = SurOrangeConteneur,
    background = FondClair,
    onBackground = SurFondClair,
    surface = FondClair,
    onSurface = SurFondClair,
    surfaceVariant = VarianteClaire,
    onSurfaceVariant = SurVarianteClaire
)

private val DarkColorScheme = darkColorScheme(
    primary = VertTerrainSombre,
    onPrimary = SurVertTerrainSombre,
    primaryContainer = VertConteneurSombre,
    onPrimaryContainer = SurVertConteneurSombre,
    secondary = OrangeBallonSombre,
    onSecondary = SurOrangeBallonSombre,
    secondaryContainer = OrangeConteneurSombre,
    onSecondaryContainer = SurOrangeConteneurSombre,
    background = FondSombre,
    onBackground = SurFondSombre,
    surface = FondSombre,
    onSurface = SurFondSombre,
    surfaceVariant = VarianteSombre,
    onSurfaceVariant = SurVarianteSombre
)

@Composable
fun SportsAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
