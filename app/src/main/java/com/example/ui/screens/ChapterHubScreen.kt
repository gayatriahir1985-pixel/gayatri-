package com.example.ui.screens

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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.ChapterMeta
import com.example.ui.components.CircularBackButton
import com.example.ui.components.paperDotGrid
import com.example.ui.theme.BranchBlue
import com.example.ui.theme.BranchLavender
import com.example.ui.theme.BranchRose
import com.example.ui.theme.BranchSage
import com.example.ui.theme.InkBlack
import com.example.ui.theme.NotesCyan
import com.example.ui.theme.NotesNavy
import com.example.ui.theme.NotesNavyLight
import com.example.ui.theme.PaperCream
import com.example.ui.theme.PaperSoft
import com.example.ui.theme.QuizGold

@Composable
fun ChapterHubScreen(
    chapter: ChapterMeta,
    onOpenVideo: () -> Unit,
    onOpenNotes: () -> Unit,
    onOpenPoster: () -> Unit,
    onOpenMindMap: () -> Unit,
    onOpenPodcast: () -> Unit,
    onOpenFlashcards: () -> Unit,
    onOpenQuiz: () -> Unit,
    onBack: () -> Unit
) {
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
                .widthIn(max = 600.dp),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Top bar matching video 0:08
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularBackButton(onClick = onBack, testTag = "chapter_hub_back")
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "${chapter.number}. ${chapter.titleHi}",
                            style = MaterialTheme.typography.titleMedium,
                            color = InkBlack,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "कक्षा ${chapter.classNumber} | ${chapter.subjectHi}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.width(48.dp))
                }
            }

            // Section 1: Learning Material (asymmetric layout matching video 0:08-0:14)
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(R.string.learning_material),
                        style = MaterialTheme.typography.titleLarge,
                        color = InkBlack,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        // Left Column: Video, Notes, Mind Maps
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Video chalkboard card
                            HubTileWrapper(
                                label = stringResource(R.string.video_label),
                                testTag = "hub_video_tile",
                                onClick = onOpenVideo
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFF171A1E),
                                    shadowElevation = 4.dp,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(94.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Canvas(modifier = Modifier.fillMaxSize()) {
                                            drawCircle(
                                                color = Color.White.copy(alpha = 0.08f),
                                                radius = size.minDimension * 0.4f,
                                                center = Offset(size.width * 0.2f, size.height * 0.25f)
                                            )
                                            drawLine(
                                                color = NotesCyan.copy(alpha = 0.3f),
                                                start = Offset(12f, size.height - 16f),
                                                end = Offset(size.width - 12f, 16f),
                                                strokeWidth = 2f
                                            )
                                        }
                                        Box(
                                            modifier = Modifier
                                                .size(40.dp)
                                                .clip(CircleShape)
                                                .background(Color.White.copy(alpha = 0.9f)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = Icons.Filled.PlayArrow,
                                                contentDescription = null,
                                                tint = InkBlack,
                                                modifier = Modifier.size(26.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            // Notes spiral notebook card
                            HubTileWrapper(
                                label = stringResource(R.string.notes_label),
                                testTag = "hub_notes_tile",
                                onClick = onOpenNotes
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = NotesNavy,
                                    shadowElevation = 4.dp,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(86.dp)
                                ) {
                                    Row(modifier = Modifier.fillMaxSize()) {
                                        // Spiral binding strip
                                        Column(
                                            modifier = Modifier
                                                .width(12.dp)
                                                .padding(vertical = 6.dp),
                                            verticalArrangement = Arrangement.SpaceEvenly,
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            repeat(5) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(6.dp)
                                                        .clip(CircleShape)
                                                        .background(PaperSoft)
                                                )
                                            }
                                        }
                                        Column(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .background(
                                                    Brush.linearGradient(
                                                        listOf(NotesNavy, NotesNavyLight)
                                                    )
                                                )
                                                .padding(10.dp),
                                            verticalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text(
                                                text = "मुख्य नोट्स",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = NotesCyan,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = chapter.keyRuleOrFormula,
                                                style = MaterialTheme.typography.labelMedium,
                                                color = Color.White,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }
                            }

                            // Mind Maps mini diagram card
                            HubTileWrapper(
                                label = stringResource(R.string.mind_maps_label),
                                testTag = "hub_mindmap_tile",
                                onClick = onOpenMindMap
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color.White,
                                    border = BorderStroke(1.dp, InkBlack.copy(alpha = 0.1f)),
                                    shadowElevation = 3.dp,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(92.dp)
                                ) {
                                    Box(modifier = Modifier.fillMaxSize()) {
                                        Canvas(modifier = Modifier.fillMaxSize()) {
                                            val c = center
                                            val targets = listOf(
                                                Offset(size.width * 0.18f, size.height * 0.25f),
                                                Offset(size.width * 0.18f, size.height * 0.75f),
                                                Offset(size.width * 0.82f, size.height * 0.25f),
                                                Offset(size.width * 0.82f, size.height * 0.75f)
                                            )
                                            targets.forEach { t ->
                                                drawLine(InkBlack.copy(0.3f), c, t, strokeWidth = 2.5f, cap = StrokeCap.Round)
                                            }
                                        }
                                        // Mini pills
                                        MiniNodePill("विचार", BranchRose, Modifier.align(Alignment.TopStart).padding(8.dp))
                                        MiniNodePill("नियम", BranchBlue, Modifier.align(Alignment.BottomStart).padding(8.dp))
                                        MiniNodePill("उदाहरण", BranchSage, Modifier.align(Alignment.TopEnd).padding(8.dp))
                                        MiniNodePill("सूत्र", BranchLavender, Modifier.align(Alignment.BottomEnd).padding(8.dp))
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = Color(0xFFF7ECCE),
                                            border = BorderStroke(1.dp, InkBlack.copy(0.4f)),
                                            modifier = Modifier.align(Alignment.Center)
                                        ) {
                                            Text(
                                                text = "अध्याय ${chapter.number}",
                                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                                                color = InkBlack,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Right Column: Tall Poster + Circular Podcast CD
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Tall Infographic Poster card
                            HubTileWrapper(
                                label = stringResource(R.string.poster_label),
                                testTag = "hub_poster_tile",
                                onClick = onOpenPoster
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFFE9F3FA),
                                    border = BorderStroke(1.dp, InkBlack.copy(alpha = 0.14f)),
                                    shadowElevation = 4.dp,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(174.dp)
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(8.dp),
                                        verticalArrangement = Arrangement.spacedBy(5.dp)
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = NotesNavy,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(
                                                text = chapter.titleHi,
                                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                                                color = Color.White,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
                                            )
                                        }
                                        Row(
                                            modifier = Modifier.weight(1f),
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            PosterMiniBlock(BranchRose, "अवलोकन", Modifier.weight(1f).fillMaxSize())
                                            PosterMiniBlock(BranchBlue, "मॉडलिंग", Modifier.weight(1f).fillMaxSize())
                                        }
                                        Row(
                                            modifier = Modifier.weight(1f),
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            PosterMiniBlock(BranchSage, "SI मात्रक", Modifier.weight(1f).fillMaxSize())
                                            PosterMiniBlock(BranchLavender, "सिद्धांत", Modifier.weight(1f).fillMaxSize())
                                        }
                                    }
                                }
                            }

                            // Circular Vinyl/CD Podcast Card matching video 0:08
                            HubTileWrapper(
                                label = stringResource(R.string.podcast_label),
                                testTag = "hub_podcast_tile",
                                onClick = onOpenPodcast
                            ) {
                                Box(
                                    modifier = Modifier.size(134.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .clip(CircleShape)
                                            .background(
                                                Brush.sweepGradient(
                                                    listOf(
                                                        Color(0xFFDFDAD0),
                                                        Color(0xFFF7F4EE),
                                                        Color(0xFFCFD6DC),
                                                        Color(0xFFEAE5DB),
                                                        Color(0xFFDFDAD0)
                                                    )
                                                )
                                            )
                                            .border(1.5.dp, InkBlack.copy(0.28f), CircleShape),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Canvas(modifier = Modifier.fillMaxSize()) {
                                            drawCircle(
                                                color = InkBlack.copy(0.14f),
                                                radius = size.minDimension * 0.36f,
                                                style = androidx.compose.ui.graphics.drawscope.Stroke(2f)
                                            )
                                            drawCircle(
                                                color = InkBlack.copy(0.14f),
                                                radius = size.minDimension * 0.25f,
                                                style = androidx.compose.ui.graphics.drawscope.Stroke(2f)
                                            )
                                        }
                                        Text(
                                            text = "ऑडियो सारांश\n${chapter.podcastDurationLabel}",
                                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp),
                                            color = InkBlack.copy(0.75f),
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier.padding(top = 66.dp)
                                        )
                                        Box(
                                            modifier = Modifier
                                                .size(28.dp)
                                                .clip(CircleShape)
                                                .background(PaperCream)
                                                .border(1.5.dp, InkBlack.copy(0.35f), CircleShape)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Section 2: Practice Material matching video 0:08
            item {
                Spacer(modifier = Modifier.height(6.dp))
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(R.string.practice_material),
                        style = MaterialTheme.typography.titleLarge,
                        color = InkBlack,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.Bottom
                    ) {
                        // Flashcards fanned stack
                        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                            HubTileWrapper(
                                label = stringResource(R.string.flashcards_label),
                                testTag = "hub_flashcards_tile",
                                onClick = onOpenFlashcards
                            ) {
                                Box(
                                    modifier = Modifier
                                        .width(120.dp)
                                        .height(84.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(width = 86.dp, height = 62.dp)
                                            .offset(x = (-14).dp, y = (-2).dp)
                                            .rotate(-14f)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(Color(0xFFAAD7E8))
                                            .border(1.dp, InkBlack.copy(0.15f), RoundedCornerShape(8.dp))
                                    )
                                    Box(
                                        modifier = Modifier
                                            .size(width = 86.dp, height = 62.dp)
                                            .offset(x = 12.dp, y = 2.dp)
                                            .rotate(10f)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(Color(0xFFF6E38E))
                                            .border(1.dp, InkBlack.copy(0.15f), RoundedCornerShape(8.dp))
                                    )
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = Color.White,
                                        shadowElevation = 4.dp,
                                        border = BorderStroke(1.dp, InkBlack.copy(0.15f)),
                                        modifier = Modifier.size(width = 92.dp, height = 66.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Box(
                                                modifier = Modifier
                                                    .size(34.dp)
                                                    .clip(CircleShape)
                                                    .background(Color(0xFF45423E)),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Filled.Bolt,
                                                    contentDescription = null,
                                                    tint = QuizGold,
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Topic wise Quiz speech bubble
                        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                            HubTileWrapper(
                                label = stringResource(R.string.quiz_label),
                                testTag = "hub_quiz_tile",
                                onClick = onOpenQuiz
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(
                                        topStart = 42.dp,
                                        topEnd = 42.dp,
                                        bottomEnd = 42.dp,
                                        bottomStart = 8.dp
                                    ),
                                    color = Color(0xFFF4E192),
                                    shadowElevation = 4.dp,
                                    border = BorderStroke(1.dp, InkBlack.copy(0.14f)),
                                    modifier = Modifier
                                        .width(126.dp)
                                        .height(82.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = "क्विज़",
                                            style = MaterialTheme.typography.headlineLarge,
                                            color = InkBlack,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun HubTileWrapper(
    label: String,
    testTag: String,
    onClick: () -> Unit,
    content: @Composable () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(4.dp)
            .testTag(testTag)
    ) {
        content()
        Spacer(modifier = Modifier.height(6.dp))
        Surface(
            shape = RoundedCornerShape(50),
            color = Color.White,
            border = BorderStroke(1.dp, InkBlack.copy(0.1f)),
            shadowElevation = 1.dp
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = InkBlack,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
private fun MiniNodePill(text: String, bg: Color, modifier: Modifier = Modifier) {
    Surface(shape = RoundedCornerShape(6.dp), color = bg, modifier = modifier) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp),
            color = InkBlack,
            modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
        )
    }
}

@Composable
private fun PosterMiniBlock(bg: Color, title: String, modifier: Modifier = Modifier) {
    Surface(shape = RoundedCornerShape(6.dp), color = bg, modifier = modifier) {
        Column(
            modifier = Modifier.padding(5.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp),
                color = InkBlack,
                fontWeight = FontWeight.Bold
            )
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Box(modifier = Modifier.fillMaxWidth(0.9f).height(3.dp).background(InkBlack.copy(0.22f), RoundedCornerShape(2.dp)))
                Box(modifier = Modifier.fillMaxWidth(0.7f).height(3.dp).background(InkBlack.copy(0.18f), RoundedCornerShape(2.dp)))
                Box(modifier = Modifier.fillMaxWidth(0.8f).height(3.dp).background(InkBlack.copy(0.15f), RoundedCornerShape(2.dp)))
            }
        }
    }
}
