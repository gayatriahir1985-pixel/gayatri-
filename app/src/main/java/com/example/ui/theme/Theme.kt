package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val StudyLightColors = lightColorScheme(
    primary = InkBlack,
    onPrimary = PaperCard,
    primaryContainer = NcertSage,
    onPrimaryContainer = InkBlack,
    secondary = FlashcardPurple,
    onSecondary = PaperCard,
    secondaryContainer = PracticeBlue,
    onSecondaryContainer = InkBlack,
    tertiary = PodcastBrown,
    onTertiary = PaperCard,
    tertiaryContainer = ResumeCardWarm,
    onTertiaryContainer = InkBrown,
    background = PaperCream,
    onBackground = InkBlack,
    surface = PaperCard,
    onSurface = InkBlack,
    surfaceVariant = PaperSoft,
    onSurfaceVariant = MutedInk,
    outline = HairlineBorder,
    outlineVariant = SoftBorder,
    error = ReviewRedFg,
    onError = PaperCard,
    errorContainer = ReviewRedBg,
    onErrorContainer = ReviewRedFg
)

val StudyShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun AdhyayanTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = StudyLightColors,
        typography = Typography,
        shapes = StudyShapes,
        content = content
    )
}
