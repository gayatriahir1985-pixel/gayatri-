package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.catalog.OtherClassesCatalog
import com.example.data.local.QuizScoreEntity
import com.example.ui.components.CircularBackButton
import com.example.ui.components.paperDotGrid
import com.example.ui.theme.CorrectGreenBg
import com.example.ui.theme.CorrectGreenFg
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.InkBlack
import com.example.ui.theme.PaperCream
import com.example.ui.theme.PracticeBlue
import com.example.ui.theme.QuizGold

@Composable
fun PracticeWorldScreen(
    recentScores: List<QuizScoreEntity>,
    onStartChapterQuiz: (chapterId: String) -> Unit,
    onStartChapterFlashcards: (chapterId: String) -> Unit,
    onBack: () -> Unit
) {
    val featuredChapters = OtherClassesCatalog.allBooksFlat
        .flatMap { it.chapters }
        .take(8)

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
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularBackButton(onClick = onBack, testTag = "practice_back_button")
                    Column {
                        Text(
                            text = stringResource(R.string.practice_world_title),
                            style = MaterialTheme.typography.headlineSmall,
                            color = InkBlack,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "तेज क्विज़ और फ्लैशकार्ड से रैंक बढ़ाएं",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Stats Banner
            item {
                val totalQuizzes = recentScores.size
                val avgPct = if (totalQuizzes > 0) {
                    recentScores.map { if (it.total > 0) (it.score * 100) / it.total else 0 }.average().toInt()
                } else 0

                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = PracticeBlue,
                    border = BorderStroke(1.5.dp, HairlineBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("हल किए गए क्विज़", style = MaterialTheme.typography.labelMedium, color = InkBlack.copy(0.75f))
                            Text("$totalQuizzes", style = MaterialTheme.typography.displayMedium, color = InkBlack, fontWeight = FontWeight.Bold)
                        }
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("औसत सटीकता", style = MaterialTheme.typography.labelMedium, color = InkBlack.copy(0.75f))
                            Text("$avgPct%", style = MaterialTheme.typography.displayMedium, color = CorrectGreenFg, fontWeight = FontWeight.Bold)
                        }
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .clip(CircleShape)
                                .background(QuizGold),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Outlined.EmojiEvents, contentDescription = null, tint = InkBlack, modifier = Modifier.size(28.dp))
                        }
                    }
                }
            }

            item {
                Text(
                    text = "त्वरित अभ्यास चुनौतियां",
                    style = MaterialTheme.typography.titleLarge,
                    color = InkBlack,
                    fontWeight = FontWeight.Bold
                )
            }

            items(featuredChapters, key = { it.id }) { chapter ->
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, InkBlack.copy(0.14f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Surface(shape = RoundedCornerShape(50), color = PracticeBlue) {
                                Text(
                                    text = "कक्षा ${chapter.classNumber} • ${chapter.subjectHi}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = InkBlack,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Text(
                            text = chapter.titleHi,
                            style = MaterialTheme.typography.titleMedium,
                            color = InkBlack,
                            fontWeight = FontWeight.Bold
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = InkBlack,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { onStartChapterQuiz(chapter.id) }
                                    .testTag("practice_quiz_${chapter.id}")
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text("क्विज़ खेलें", style = MaterialTheme.typography.labelLarge, color = Color.White)
                                }
                            }
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFF5E599),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { onStartChapterFlashcards(chapter.id) }
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Outlined.Bolt, contentDescription = null, tint = InkBlack, modifier = Modifier.size(18.dp))
                                    Text("फ्लैशकार्ड", style = MaterialTheme.typography.labelLarge, color = InkBlack)
                                }
                            }
                        }
                    }
                }
            }

            if (recentScores.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "हाल के परिणाम",
                        style = MaterialTheme.typography.titleLarge,
                        color = InkBlack,
                        fontWeight = FontWeight.Bold
                    )
                }
                items(recentScores.take(5), key = { it.id }) { s ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = CorrectGreenBg,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(s.chapterTitleHi, style = MaterialTheme.typography.titleSmall, color = InkBlack)
                                Text(s.subjectHi, style = MaterialTheme.typography.labelSmall, color = CorrectGreenFg)
                            }
                            Text(
                                text = "${s.score}/${s.total}",
                                style = MaterialTheme.typography.titleMedium,
                                color = CorrectGreenFg,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
