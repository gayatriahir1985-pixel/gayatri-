package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.ChapterFullContent
import com.example.ui.components.CircularBackButton
import com.example.ui.components.paperDotGrid
import com.example.ui.theme.CorrectGreenBg
import com.example.ui.theme.CorrectGreenFg
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.InkBlack
import com.example.ui.theme.PaperCream
import com.example.ui.theme.PaperSoft
import com.example.ui.theme.QuizGold
import com.example.ui.theme.QuizHintBg
import com.example.ui.theme.ReviewRedBg
import com.example.ui.theme.ReviewRedFg

@Composable
fun QuizScreen(
    content: ChapterFullContent,
    onQuizCompleted: (score: Int, total: Int) -> Unit,
    onBack: () -> Unit
) {
    val questions = content.quizQuestions
    var qIndex by remember(content.chapter.id) { mutableIntStateOf(0) }
    var score by remember(content.chapter.id) { mutableIntStateOf(0) }
    var selectedOption by remember(qIndex, content.chapter.id) { mutableStateOf<Int?>(null) }
    var showHint by remember(qIndex, content.chapter.id) { mutableStateOf(false) }
    var finished by remember(content.chapter.id) { mutableStateOf(false) }

    val letters = listOf("A", "B", "C", "D")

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
                .widthIn(max = 580.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top bar matching video 1:23
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CircularBackButton(onClick = onBack, testTag = "quiz_back_button")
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

            if (finished) {
                item {
                    val percent = if (questions.isNotEmpty()) (score * 100) / questions.size else 0
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = Color.White,
                        border = BorderStroke(1.5.dp, HairlineBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(CircleShape)
                                    .background(QuizGold),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.EmojiEvents,
                                    contentDescription = null,
                                    tint = InkBlack,
                                    modifier = Modifier.size(38.dp)
                                )
                            }
                            Text(
                                text = "क्विज़ पूर्ण हुआ!",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = InkBlack
                            )
                            Text(
                                text = "$score / ${questions.size} सही ($percent%)",
                                style = MaterialTheme.typography.displayMedium,
                                color = CorrectGreenFg,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = when {
                                    percent >= 80 -> "शानदार प्रदर्शन! इस अध्याय पर आपकी पकड़ बेहतरीन है।"
                                    percent >= 50 -> "अच्छा प्रयास! एक बार नोट्स व फ्लैशकार्ड दोहराकर फिर कोशिश करें।"
                                    else -> "शुरुआत अच्छी है! पहले नोट्स और माइंड मैप देखें, फिर क्विज़ दें।"
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Button(
                                onClick = {
                                    qIndex = 0
                                    score = 0
                                    selectedOption = null
                                    showHint = false
                                    finished = false
                                },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("quiz_retry_button")
                            ) {
                                Text("दोबारा प्रयास करें")
                            }
                            OutlinedButton(
                                onClick = onBack,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                            ) {
                                Text("अध्याय पर वापस जाएं")
                            }
                        }
                    }
                }
            } else {
                val question = questions[qIndex]

                // Progress & Score row
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "प्रश्न ${qIndex + 1} / ${questions.size}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "स्कोर: $score",
                            style = MaterialTheme.typography.titleSmall,
                            color = CorrectGreenFg,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Question text
                item {
                    Text(
                        text = question.questionHi,
                        style = MaterialTheme.typography.titleLarge,
                        color = InkBlack,
                        fontWeight = FontWeight.Medium
                    )
                }

                // Hint toggle matching video 1:23
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = QuizHintBg,
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { showHint = !showHint }
                                .testTag("quiz_hint_toggle")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Lightbulb,
                                    contentDescription = null,
                                    tint = Color(0xFF9A7B0A),
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = stringResource(R.string.need_hint),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color(0xFF7D6305)
                                )
                            }
                        }
                        AnimatedVisibility(visible = showHint) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = QuizHintBg.copy(alpha = 0.7f),
                                border = BorderStroke(1.dp, QuizGold),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "संकेत: ${question.hintHi}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = InkBlack,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                }

                // Option cards A, B, C, D matching video 1:23
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        question.optionsHi.forEachIndexed { idx, optText ->
                            val isChosen = selectedOption == idx
                            val isRight = idx == question.correctIndex
                            val answered = selectedOption != null

                            val cardBg = when {
                                answered && isRight -> CorrectGreenBg
                                answered && isChosen && !isRight -> ReviewRedBg
                                else -> Color.White
                            }
                            val borderColor = when {
                                answered && isRight -> CorrectGreenFg
                                answered && isChosen && !isRight -> ReviewRedFg
                                else -> InkBlack.copy(0.12f)
                            }
                            val badgeBg = when {
                                answered && isRight -> CorrectGreenFg
                                answered && isChosen && !isRight -> ReviewRedFg
                                else -> PaperSoft
                            }
                            val badgeFg = if (answered && (isRight || isChosen)) Color.White else InkBlack

                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = cardBg,
                                border = BorderStroke(if (answered && (isRight || isChosen)) 1.5.dp else 1.dp, borderColor),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable(enabled = !answered) {
                                        selectedOption = idx
                                        if (idx == question.correctIndex) score += 1
                                    }
                                    .testTag("quiz_option_$idx")
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(CircleShape)
                                            .background(badgeBg),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = letters.getOrElse(idx) { "${idx + 1}" },
                                            style = MaterialTheme.typography.labelLarge,
                                            color = badgeFg,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Text(
                                        text = optText,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = InkBlack,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (answered && isRight) {
                                        Icon(
                                            imageVector = Icons.Outlined.CheckCircle,
                                            contentDescription = null,
                                            tint = CorrectGreenFg
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Explanation + Next CTA
                if (selectedOption != null) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = Color.White,
                            border = BorderStroke(1.dp, InkBlack.copy(0.14f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = if (selectedOption == question.correctIndex) "बिल्कुल सही उत्तर!" else "सही व्याख्या देखें:",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (selectedOption == question.correctIndex) CorrectGreenFg else ReviewRedFg,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = question.explanationHi,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = InkBlack
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = {
                                if (qIndex + 1 < questions.size) {
                                    qIndex += 1
                                } else {
                                    onQuizCompleted(score, questions.size)
                                    finished = true
                                }
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("quiz_next_button")
                        ) {
                            Text(
                                text = if (qIndex + 1 < questions.size) "अगला प्रश्न" else "परिणाम देखें",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
