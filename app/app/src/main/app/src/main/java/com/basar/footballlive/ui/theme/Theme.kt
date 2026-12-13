package com.basar.footballlive.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val DeepNavy = Color(0xFF0A0E23)
val DarkCard = Color(0xFF151A35)
val AccentPurple = Color(0xFF6C4CF1)
val BrightGreen = Color(0xFF00E676)
val TextWhite = Color(0xFFF5F6FF)
val TextMuted = Color(0xFFA7ACC8)

private val FootballDarkColors = darkColorScheme(
    primary = AccentPurple,
    onPrimary = Color.White,
    secondary = BrightGreen,
    onSecondary = Color.Black,
    background = DeepNavy,
    onBackground = TextWhite,
    surface = DarkCard,
    onSurface = TextWhite,
    surfaceVariant = DarkCard,
    onSurfaceVariant = TextMuted
)

@Composable
fun FootballLiveTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = FootballDarkColors, content = content)
}
