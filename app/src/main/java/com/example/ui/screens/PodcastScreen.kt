package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.Forward10
import androidx.compose.material.icons.outlined.Replay10
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.ChapterFullContent
import com.example.ui.components.CircularBackButton
import com.example.ui.components.paperDotGrid
import com.example.ui.theme.InkBlack
import com.example.ui.theme.PaperCream
import com.example.ui.theme.PodcastBeige
import com.example.ui.theme.PodcastBrown
import com.example.util.HindiTtsPlayer
import kotlinx.coroutines.delay

@Composable
fun PodcastScreen(
    content: ChapterFullContent,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val tts = remember(context) { HindiTtsPlayer(context) }
    val segments = content.podcastSegments
    val totalDurationSec = segments.size * 20

    var isPlaying by remember { mutableStateOf(false) }
    var elapsedSec by remember { mutableIntStateOf(0) }
    val currentSegmentIdx = (elapsedSec / 20).coerceIn(0, (segments.size - 1).coerceAtLeast(0))

    val infinite = rememberInfiniteTransition(label = "cd_spin")
    val spinAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "disc_angle"
    )

    val waveformHeights = remember {
        listOf(
            0.35f, 0.55f, 0.42f, 0.78f, 0.92f, 0.6f, 0.3f, 0.68f, 0.85f, 0.45f,
            0.72f, 0.96f, 0.58f, 0.4f, 0.75f, 0.64f, 0.88f, 0.5f, 0.36f, 0.8f,
            0.94f, 0.52f, 0.66f, 0.44f, 0.76f, 0.86f, 0.48f, 0.62f, 0.9f, 0.38f,
            0.7f, 0.54f, 0.82f, 0.4f, 0.56f
        )
    }

    DisposableEffect(Unit) {
        onDispose { tts.release() }
    }

    LaunchedEffect(isPlaying, currentSegmentIdx) {
        if (isPlaying) {
            tts.speak(segments[currentSegmentIdx])
        } else {
            tts.stop()
        }
    }

    LaunchedEffect(isPlaying) {
        while (isPlaying) {
            delay(1000L)
            if (elapsedSec < totalDurationSec) {
                elapsedSec += 1
            } else {
                isPlaying = false
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PaperCream)
            .paperDotGrid(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 560.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Top bar matching video 1:27
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CircularBackButton(
                        onClick = {
                            tts.stop()
                            onBack()
                        },
                        testTag = "podcast_back_button"
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "${content.chapter.number}. ${content.chapter.titleHi}",
                            style = MaterialTheme.typography.titleSmall,
                            color = InkBlack,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "कक्षा ${content.chapter.classNumber} | ${content.chapter.subjectHi}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.width(48.dp))
                }
            }

            // Vintage Square Turntable CD Frame matching video 1:28
            item {
                Surface(
                    shape = RoundedCornerShape(28.dp),
                    color = PodcastBeige,
                    border = BorderStroke(1.5.dp, Color(0xFFCBBBA2)),
                    shadowElevation = 6.dp,
                    modifier = Modifier
                        .size(296.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        // Four corner screws
                        CornerScrew(Modifier.align(Alignment.TopStart).padding(16.dp))
                        CornerScrew(Modifier.align(Alignment.TopEnd).padding(16.dp))
                        CornerScrew(Modifier.align(Alignment.BottomStart).padding(16.dp))
                        CornerScrew(Modifier.align(Alignment.BottomEnd).padding(16.dp))

                        // Dark platter ring
                        Box(
                            modifier = Modifier
                                .size(236.dp)
                                .align(Alignment.Center)
                                .clip(CircleShape)
                                .background(Color(0xFF282623))
                                .padding(8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            // Spinning CD Disc
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .rotate(if (isPlaying) spinAngle else 0f)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.sweepGradient(
                                            listOf(
                                                Color(0xFFEBE4D7),
                                                Color(0xFFD5DEE5),
                                                Color(0xFFF9F6F0),
                                                Color(0xFFC5CFD6),
                                                Color(0xFFEBE4D7)
                                            )
                                        )
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Canvas(modifier = Modifier.fillMaxSize()) {
                                    drawCircle(
                                        color = InkBlack.copy(0.14f),
                                        radius = size.minDimension * 0.42f,
                                        style = Stroke(2f)
                                    )
                                    drawCircle(
                                        color = InkBlack.copy(0.12f),
                                        radius = size.minDimension * 0.34f,
                                        style = Stroke(2f)
                                    )
                                    drawCircle(
                                        color = PodcastBrown.copy(0.3f),
                                        radius = size.minDimension * 0.23f,
                                        style = Stroke(12f)
                                    )
                                    // Marker notch so rotation is visible
                                    drawLine(
                                        color = PodcastBrown,
                                        start = Offset(center.x, 12f),
                                        end = Offset(center.x, 42f),
                                        strokeWidth = 6f
                                    )
                                }
                                Text(
                                    text = "हिंदी ऑडियो\nपॉडकास्ट",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = InkBlack.copy(0.7f),
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.padding(bottom = 86.dp)
                                )
                                Box(
                                    modifier = Modifier
                                        .size(56.dp)
                                        .clip(CircleShape)
                                        .background(PaperCream)
                                        .border(2.dp, Color(0xFFB5A996), CircleShape)
                                )
                            }
                        }
                    }
                }
            }

            // Title & Waveform scrubber matching video 1:29
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = content.chapter.titleHi,
                        style = MaterialTheme.typography.headlineSmall,
                        color = InkBlack,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    val progressFraction = if (totalDurationSec > 0) {
                        elapsedSec.toFloat() / totalDurationSec.toFloat()
                    } else 0f

                    // Interactive waveform bars
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                    ) {
                        val count = waveformHeights.size
                        val slot = size.width / count
                        val barWidth = slot * 0.52f
                        waveformHeights.forEachIndexed { idx, hRatio ->
                            val barH = size.height * hRatio
                            val isPlayed = (idx.toFloat() / count) <= progressFraction
                            drawRoundRect(
                                color = if (isPlayed) PodcastBrown else InkBlack.copy(alpha = 0.72f),
                                topLeft = Offset(idx * slot + (slot - barWidth) / 2f, (size.height - barH) / 2f),
                                size = Size(barWidth, barH),
                                cornerRadius = CornerRadius(4f, 4f)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = formatMmSs(elapsedSec),
                            style = MaterialTheme.typography.labelLarge,
                            color = InkBlack
                        )
                        Text(
                            text = formatMmSs(totalDurationSec),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    // Controls: -15s | Terracotta Play/Pause | +15s
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(28.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { elapsedSec = (elapsedSec - 15).coerceAtLeast(0) },
                            modifier = Modifier
                                .size(52.dp)
                                .testTag("podcast_rewind")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Replay10,
                                contentDescription = "पीछे जाएं",
                                tint = InkBlack,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                        Surface(
                            shape = CircleShape,
                            color = PodcastBrown,
                            shadowElevation = 4.dp,
                            modifier = Modifier
                                .size(70.dp)
                                .clip(CircleShape)
                                .clickable { isPlaying = !isPlaying }
                                .testTag("podcast_play_pause")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                    contentDescription = if (isPlaying) "रोकें" else "चलाएं",
                                    tint = Color.White,
                                    modifier = Modifier.size(38.dp)
                                )
                            }
                        }
                        IconButton(
                            onClick = { elapsedSec = (elapsedSec + 15).coerceAtMost(totalDurationSec) },
                            modifier = Modifier
                                .size(52.dp)
                                .testTag("podcast_forward")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Forward10,
                                contentDescription = "आगे बढ़ें",
                                tint = InkBlack,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                }
            }

            // Active Hindi transcript card
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, InkBlack.copy(0.12f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "वर्तमान अंश (${currentSegmentIdx + 1}/${segments.size})",
                            style = MaterialTheme.typography.labelLarge,
                            color = PodcastBrown,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = segments[currentSegmentIdx],
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkBlack
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun CornerScrew(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(14.dp)
            .clip(CircleShape)
            .background(Color(0xFFD6C7AE))
            .border(1.dp, Color(0xFFB5A48A), CircleShape)
    )
}
