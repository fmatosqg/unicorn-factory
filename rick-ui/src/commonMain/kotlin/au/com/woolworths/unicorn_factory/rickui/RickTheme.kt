package au.com.woolworths.unicorn_factory.rickui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val RickColors = lightColorScheme(
    primary = Color(0xFF2E7D32),
    onPrimary = Color.White,
    surface = Color(0xFFE8F5E9),
    onSurface = Color(0xFF1B1B1B),
)

@Composable
fun RickTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = RickColors, content = content)
}
