package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
  primary = TerracottaPrimary,
  onPrimary = Color.White,
  primaryContainer = TerracottaContainer,
  onPrimaryContainer = OnTerracottaContainer,
  secondary = SageSecondary,
  onSecondary = Color.White,
  secondaryContainer = SageContainer,
  onSecondaryContainer = OnSageContainer,
  tertiary = AmberTertiary,
  onTertiary = Color.White,
  tertiaryContainer = AmberContainer,
  onTertiaryContainer = OnAmberContainer,
  background = SandBackground,
  onBackground = TextPrimary,
  surface = SandSurface,
  onSurface = TextPrimary,
  surfaceVariant = SandSurfaceVariant,
  onSurfaceVariant = TextSecondary,
  outline = SandBorder
)

private val DarkColorScheme = darkColorScheme(
  primary = TerracottaLight,
  onPrimary = OnTerracottaContainer,
  primaryContainer = TerracottaDark,
  onPrimaryContainer = TerracottaContainer,
  secondary = SageLight,
  onSecondary = OnSageContainer,
  secondaryContainer = SageSecondary,
  onSecondaryContainer = SageContainer,
  tertiary = AmberTertiary,
  onTertiary = Color.White,
  tertiaryContainer = AmberContainer,
  onTertiaryContainer = OnAmberContainer,
  background = Color(0xFF1E1A17),
  onBackground = Color(0xFFEFE8E2),
  surface = Color(0xFF28231F),
  onSurface = Color(0xFFEFE8E2),
  surfaceVariant = Color(0xFF38312B),
  onSurfaceVariant = Color(0xFFD6CBC1),
  outline = Color(0xFF554B42)
)

@Composable
fun ArtisanCraftTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    content = content
  )
}

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  ArtisanCraftTheme(darkTheme = darkTheme, dynamicColor = dynamicColor, content = content)
}
