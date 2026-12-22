package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.Science
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.NcertBook
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.InkBlack
import com.example.ui.theme.PaperDot
import com.example.ui.theme.PaperSoft
import com.example.ui.theme.WoodFront
import com.example.ui.theme.WoodShadow
import com.example.ui.theme.WoodTop
import com.example.ui.theme.YouTubeRed

fun Modifier.paperDotGrid(
    dotColor: Color = PaperDot,
    spacingDp: Dp = 24.dp,
    radiusDp: Dp = 1.dp
): Modifier = this.drawBehind {
    val spacing = spacingDp.toPx()
    val radius = radiusDp.toPx()
    var y = spacing / 2f
    while (y < size.height) {
        var x = spacing / 2f
        while (x < size.width) {
            drawCircle(color = dotColor, radius = radius, center = Offset(x, y))
            x += spacing
        }
        y += spacing
    }
}

@Composable
fun CircularBackButton(
    onClick: () -> Unit,
    containerColor: Color = PaperSoft,
    tint: Color = InkBlack,
    testTag: String = "back_button"
) {
    Surface(
        shape = CircleShape,
        color = containerColor,
        border = BorderStroke(1.dp, InkBlack.copy(alpha = 0.08f)),
        modifier = Modifier
            .size(48.dp)
            .clip(CircleShape)
            .clickable(onClick = onClick)
            .testTag(testTag)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                contentDescription = "वापस",
                tint = tint,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@Composable
fun NcertBookCover(
    book: NcertBook,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    val icon = when {
        book.subjectHi.contains("विज्ञान") && !book.subjectHi.contains("सामाजिक") -> Icons.Outlined.Science
        book.subjectHi.contains("गणित") -> Icons.Outlined.Calculate
        book.subjectHi.contains("सामाजिक") -> Icons.Outlined.Public
        book.subjectHi.contains("भौतिक") || book.subjectHi.contains("रसायन") -> Icons.Outlined.Science
        else -> Icons.Outlined.AutoStories
    }

    Box(
        modifier = modifier
            .shadow(elevation = if (compact) 3.dp else 8.dp, shape = RoundedCornerShape(6.dp))
            .clip(RoundedCornerShape(topStart = 4.dp, bottomStart = 4.dp, topEnd = 8.dp, bottomEnd = 8.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(book.coverPrimary, book.coverSecondary)
                )
            )
            .border(
                width = 1.dp,
                color = Color.Black.copy(alpha = 0.16f),
                shape = RoundedCornerShape(topStart = 4.dp, bottomStart = 4.dp, topEnd = 8.dp, bottomEnd = 8.dp)
            )
    ) {
        // Spine fold highlight
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .width(if (compact) 6.dp else 10.dp)
                .background(Color.Black.copy(alpha = 0.18f))
        )
        // Subtle decorative circles
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                color = book.coverAccent.copy(alpha = 0.22f),
                radius = size.minDimension * 0.48f,
                center = Offset(size.width * 0.82f, size.height * 0.78f)
            )
            drawCircle(
                color = Color.White.copy(alpha = 0.12f),
                radius = size.minDimension * 0.28f,
                center = Offset(size.width * 0.28f, size.height * 0.25f)
            )
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = if (compact) 8.dp else 16.dp,
                    end = if (compact) 6.dp else 10.dp,
                    top = if (compact) 6.dp else 12.dp,
                    bottom = if (compact) 6.dp else 12.dp
                ),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = RoundedCornerShape(4.dp),
                color = book.coverAccent
            ) {
                Text(
                    text = "कक्षा ${book.classNumber}",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = if (compact) 8.sp else 10.sp
                    ),
                    color = InkBlack,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = if (compact) 4.dp else 6.dp, vertical = 2.dp)
                )
            }
            Column {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color.White.copy(alpha = 0.92f),
                    modifier = Modifier.size(if (compact) 16.dp else 26.dp)
                )
                Spacer(modifier = Modifier.height(if (compact) 2.dp else 6.dp))
                Text(
                    text = book.titleHi,
                    style = if (compact) MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp, lineHeight = 10.sp)
                    else MaterialTheme.typography.titleSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                if (!compact) {
                    Text(
                        text = "NCERT • हिंदी",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}

@Composable
fun WoodenShelfPlank(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()) {
        // Top bevel of wood shelf
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(topStart = 3.dp, topEnd = 3.dp))
                .background(WoodTop)
        )
        // Front edge face of shelf
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(bottomStart = 4.dp, bottomEnd = 4.dp))
                .background(
                    Brush.verticalGradient(colors = listOf(WoodFront, WoodShadow))
                )
        )
    }
}

@Composable
fun CrossedSwordsArtwork(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        // First blade
        val b1 = Path().apply {
            moveTo(w * 0.22f, h * 0.72f)
            lineTo(w * 0.76f, h * 0.14f)
            lineTo(w * 0.84f, h * 0.16f)
            lineTo(w * 0.82f, h * 0.24f)
            lineTo(w * 0.28f, h * 0.78f)
            close()
        }
        drawPath(b1, color = Color(0xFFE7EEF5))
        drawPath(b1, color = InkBlack, style = Stroke(width = 3f))
        // Guard 1
        drawLine(Color(0xFFE8B44B), Offset(w * 0.18f, h * 0.62f), Offset(w * 0.36f, h * 0.82f), strokeWidth = 10f, cap = StrokeCap.Round)
        drawLine(InkBlack, Offset(w * 0.12f, h * 0.88f), Offset(w * 0.26f, h * 0.74f), strokeWidth = 9f, cap = StrokeCap.Round)

        // Second blade
        val b2 = Path().apply {
            moveTo(w * 0.78f, h * 0.72f)
            lineTo(w * 0.24f, h * 0.14f)
            lineTo(w * 0.16f, h * 0.16f)
            lineTo(w * 0.18f, h * 0.24f)
            lineTo(w * 0.72f, h * 0.78f)
            close()
        }
        drawPath(b2, color = Color(0xFFF3F6FA))
        drawPath(b2, color = InkBlack, style = Stroke(width = 3f))
        // Guard 2
        drawLine(Color(0xFFE8B44B), Offset(w * 0.82f, h * 0.62f), Offset(w * 0.64f, h * 0.82f), strokeWidth = 10f, cap = StrokeCap.Round)
        drawLine(InkBlack, Offset(w * 0.88f, h * 0.88f), Offset(w * 0.74f, h * 0.74f), strokeWidth = 9f, cap = StrokeCap.Round)
    }
}

@Composable
fun YouTubePlayArtwork(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = YouTubeRed,
            shadowElevation = 6.dp,
            border = BorderStroke(1.5.dp, HairlineBorder),
            modifier = Modifier
                .width(86.dp)
                .height(60.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(38.dp)
                )
            }
        }
    }
}

@Composable
fun NcertBookIconArtwork(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Surface(
            shape = RoundedCornerShape(topStart = 8.dp, bottomStart = 8.dp, topEnd = 16.dp, bottomEnd = 16.dp),
            color = Color(0xFF4CA37F),
            shadowElevation = 6.dp,
            border = BorderStroke(1.5.dp, HairlineBorder),
            modifier = Modifier
                .width(68.dp)
                .height(82.dp)
        ) {
            Row {
                Box(
                    modifier = Modifier
                        .width(14.dp)
                        .fillMaxHeight()
                        .background(Color(0xFFD96459))
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Filled.MenuBook,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = Color(0xFFF6E8A6)
                    ) {
                        Text(
                            text = "हिंदी",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                            color = InkBlack,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                        )
                    }
                }
            }
        }
    }
}
