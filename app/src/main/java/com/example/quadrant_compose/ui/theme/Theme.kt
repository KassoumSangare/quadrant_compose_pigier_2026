package com.example.quadrant_compose.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

// Palette utilisée lorsque le thème sombre est actif
private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

// Palette utilisée lorsque le thème clair est actif
private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Autres couleurs par défaut pouvant être surchargées
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

/**
 * Thème Material personnalisé de l'application.
 *
 * Sélectionne automatiquement :
 * - la palette dynamique du système (Android 12+) si [dynamicColor] est activé ;
 * - sinon la palette sombre ou claire définie ci-dessus, selon [darkTheme].
 *
 * Remarque : ce thème n'est pas appliqué depuis `MainActivity`, qui utilise
 * directement le `MaterialTheme` par défaut de Material3. Il est conservé
 * tel quel (dépendance existante) sans modification de comportement.
 */
@Composable
fun Quadrant_ComposeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // La couleur dynamique est disponible à partir d'Android 12
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
