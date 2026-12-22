package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.Forward10
import androidx.compose.material.icons.outlined.Replay10
import androidx.compose.material.icons.outlined.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.ChapterFullContent
import com.example.ui.theme.NotesCyan
import com.example.ui.theme.YouTubeRed
import com.example.util.HindiTtsPlayer
import kotlinx.coroutines.delay

@Composable
fun VideoLessonScreen(
    content: ChapterFullContent,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val tts = remember(context) { HindiTtsPlayer(context) }
    val scenes = content.videoScenes
    val totalSeconds = scenes.size * 18

    var isPlaying by remember { mutableStateOf(true) }
    var elapsedSec by remember { mutableIntStateOf(0) }
    val currentSceneIdx = (elapsedSec / 18).coerceIn(0, (scenes.size - 1).coerceAtLeast(0))
    val activeScene = scenes[currentSceneIdx]

    DisposableEffect(Unit) {
        onDispose { tts.release() }
    }

    LaunchedEffect(isPlaying, currentSceneIdx) {
        if (isPlaying) {
            tts.speak(activeScene.narrationHi)
        } else {
            tts.stop()
        }
    }

    LaunchedEffect(isPlaying) {
        while (isPlaying) {
            delay(1000L)
            if (elapsedSec < totalSeconds) {
                elapsedSec += 1
            } else {
                isPlaying = false
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0E1115)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top bar matching video 0:23
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                IconButton(
                    onClick = {
                        tts.stop()
                        onBack()
                    },
                    modifier = Modifier.testTag("video_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "वापस",
                        tint = Color.White
                    )
                }
                Text(
                    text = content.chapter.titleHi,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.14f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.VolumeUp,
                            contentDescription = null,
                            tint = NotesCyan,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "हिंदी ऑडियो",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White
                        )
                    }
                }
            }

            // Chalkboard Animated Lesson Stage
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Color(0xFF1A2026),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 16.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    // Chalkboard grid lines matching video aesthetic
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val step = 64f
                        var x = 0f
                        while (x < size.width) {
                            drawLine(Color.White.copy(0.04f), Offset(x, 0f), Offset(x, size.height), 1f)
                            x += step
                        }
                        var y = 0f
                        while (y < size.height) {
                            drawLine(Color.White.copy(0.04f), Offset(0f, y), Offset(size.width, y), 1f)
                            y += step
                        }
                        drawCircle(
                            color = activeScene.accentHex.copy(0.14f),
                            radius = size.minDimension * 0.36f,
                            center = Offset(size.width * 0.85f, size.height * 0.22f)
                        )
                        drawLine(
                            color = activeScene.accentHex.copy(0.45f),
                            start = Offset(36f, size.height - 44f),
                            end = Offset(size.width * 0.45f, size.height - 44f),
                            strokeWidth = 4f,
                            cap = StrokeCap.Round
                        )
                    }

                    AnimatedContent(
                        targetState = activeScene,
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "video_scene"
                    ) { scene ->
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            verticalArrangement = Arrangement.Center
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = scene.accentHex.copy(alpha = 0.2f),
                                border = BorderStroke(1.dp, scene.accentHex)
                            ) {
                                Text(
                                    text = scene.visualTag,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = scene.accentHex,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(14.dp))
                            Text(
                                text = scene.titleHi,
                                style = MaterialTheme.typography.headlineLarge,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = scene.subtitleHi,
                                style = MaterialTheme.typography.labelLarge,
                                color = Color.White.copy(alpha = 0.65f)
                            )
                            Spacer(modifier = Modifier.height(20.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                scene.bulletsHi.forEach { line ->
                                    Row(
                                        verticalAlignment = Alignment.Top,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .padding(top = 8.dp)
                                                .size(7.dp)
                                                .clip(CircleShape)
                                                .background(scene.accentHex)
                                        )
                                        Text(
                                            text = line,
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = Color.White.copy(alpha = 0.92f)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Playback controls matching video 0:23-0:36
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { elapsedSec = (elapsedSec - 10).coerceAtLeast(0) },
                        modifier = Modifier
                            .size(52.dp)
                            .testTag("video_replay_10")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Replay10,
                            contentDescription = "10 सेकंड पीछे",
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(20.dp))
                    Surface(
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.16f),
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .clickable { isPlaying = !isPlaying }
                            .testTag("video_play_pause")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                contentDescription = if (isPlaying) "रोकें" else "चलाएं",
                                tint = Color.White,
                                modifier = Modifier.size(34.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(20.dp))
                    IconButton(
                        onClick = { elapsedSec = (elapsedSec + 10).coerceAtMost(totalSeconds) },
                        modifier = Modifier
                            .size(52.dp)
                            .testTag("video_forward_10")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Forward10,
                            contentDescription = "10 सेकंड आगे",
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }

                // Scrubber bar (red accent like video)
                Slider(
                    value = elapsedSec.toFloat(),
                    onValueChange = { elapsedSec = it.toInt().coerceIn(0, totalSeconds) },
                    valueRange = 0f..totalSeconds.toFloat().coerceAtLeast(1f),
                    colors = SliderDefaults.colors(
                        thumbColor = YouTubeRed,
                        activeTrackColor = YouTubeRed,
                        inactiveTrackColor = Color.White.copy(alpha = 0.25f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${formatMmSs(elapsedSec)} / ${formatMmSs(totalSeconds)}",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Text(
                        text = "दृश्य ${currentSceneIdx + 1} / ${scenes.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = NotesCyan
                    )
                }
            }
        }
    }
}

fun formatMmSs(totalSec: Int): String {
    val safe = totalSec.coerceAtLeast(0)
    val m = safe / 60
    val s = safe % 60
    return "%02d:%02d".format(m, s)
}
