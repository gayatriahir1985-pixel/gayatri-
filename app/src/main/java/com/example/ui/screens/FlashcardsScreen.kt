package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Shuffle
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.FlashcardProgressEntity
import com.example.data.model.ChapterFullContent
import com.example.ui.components.CircularBackButton
import com.example.ui.components.paperDotGrid
import com.example.ui.theme.CorrectGreenBg
import com.example.ui.theme.CorrectGreenFg
import com.example.ui.theme.FlashcardPurple
import com.example.ui.theme.FlashcardYellow
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.InkBlack
import com.example.ui.theme.PaperCream
import com.example.ui.theme.PaperSoft
import com.example.ui.theme.ReviewRedBg
import com.example.ui.theme.ReviewRedFg

@Composable
fun FlashcardsScreen(
    content: ChapterFullContent,
    progressList: List<FlashcardProgressEntity>,
    onMarkCard: (cardId: String, status: String) -> Unit,
    onResetProgress: () -> Unit,
    onBack: () -> Unit
) {
    var deck by remember(content.chapter.id) { mutableStateOf(content.flashcards) }
    var currentIndex by remember(content.chapter.id) { mutableIntStateOf(0) }
    var isFlipped by remember(currentIndex, deck) { mutableStateOf(false) }

    val progressMap = remember(progressList) { progressList.associateBy { it.cardId } }
    val masteredCount = progressMap.values.count { it.status == "mastered" }
    val reviewCount = progressMap.values.count { it.status == "review" }

    val activeCard = deck[currentIndex.coerceIn(0, (deck.size - 1).coerceAtLeast(0))]
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 360),
        label = "flip_rotation"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PaperCream)
            .paperDotGrid(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 560.dp)
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top bar matching video 1:16
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CircularBackButton(onClick = onBack, testTag = "flashcards_back")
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

            // Deck title + Shuffle pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "${content.chapter.subjectHi} फ्लैशकार्ड",
                        style = MaterialTheme.typography.headlineSmall,
                        color = InkBlack,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "अध्याय ${content.chapter.number}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White,
                    border = BorderStroke(1.dp, InkBlack.copy(0.2f)),
                    modifier = Modifier
                        .height(48.dp)
                        .clip(RoundedCornerShape(50))
                        .clickable {
                            deck = deck.shuffled()
                            currentIndex = 0
                            isFlipped = false
                        }
                        .testTag("flashcards_shuffle_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Shuffle,
                            contentDescription = null,
                            tint = InkBlack,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = stringResource(R.string.shuffle_label),
                            style = MaterialTheme.typography.labelLarge,
                            color = InkBlack
                        )
                    }
                }
            }

            // Progress Card matching video 1:17
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = Color.White,
                border = BorderStroke(1.dp, InkBlack.copy(0.14f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "कार्ड ${currentIndex + 1} / ${deck.size}",
                            style = MaterialTheme.typography.titleSmall,
                            color = InkBlack,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "रीसेट",
                            style = MaterialTheme.typography.labelMedium,
                            color = FlashcardPurple,
                            modifier = Modifier.clickable {
                                onResetProgress()
                                currentIndex = 0
                                isFlipped = false
                            }
                        )
                    }
                    LinearProgressIndicator(
                        progress = { ((currentIndex + 1).toFloat() / deck.size.toFloat()).coerceIn(0f, 1f) },
                        color = InkBlack,
                        trackColor = PaperSoft,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(RoundedCornerShape(50))
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "✓ $masteredCount याद हुए",
                            style = MaterialTheme.typography.labelMedium,
                            color = CorrectGreenFg,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "↻ $reviewCount दोबारा देखें",
                            style = MaterialTheme.typography.labelMedium,
                            color = ReviewRedFg,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // Fanned 3D Flippable Flashcard matching video 1:17-1:19
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                // Back decorative cards in stack
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.92f)
                        .height(250.dp)
                        .offset(y = (-12).dp)
                        .rotate(-4f)
                        .clip(RoundedCornerShape(22.dp))
                        .background(Color(0xFFB5AFCE))
                        .clickable { isFlipped = !isFlipped }
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.95f)
                        .height(250.dp)
                        .offset(y = (-6).dp)
                        .rotate(3f)
                        .clip(RoundedCornerShape(22.dp))
                        .background(Color(0xFFE7DFCF))
                )

                // Active flippable card
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = if (rotation <= 90f) Color(0xFFEBE8E1) else FlashcardYellow,
                    border = BorderStroke(1.8.dp, HairlineBorder),
                    shadowElevation = 6.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                        .graphicsLayer {
                            rotationY = rotation
                            cameraDistance = 12f * density
                        }
                        .clip(RoundedCornerShape(22.dp))
                        .clickable { isFlipped = !isFlipped }
                        .testTag("flashcard_active_surface")
                ) {
                    if (rotation <= 90f) {
                        // Question Face
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(22.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "प्र.",
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = InkBlack,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "प्रश्न",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = InkBlack.copy(0.6f)
                                )
                            }
                            Text(
                                text = activeCard.questionHi,
                                style = MaterialTheme.typography.titleLarge,
                                color = InkBlack,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                text = "– पलटने के लिए टैप करें",
                                style = MaterialTheme.typography.labelMedium,
                                color = InkBlack.copy(0.55f)
                            )
                        }
                    } else {
                        // Answer Face (mirrored back upright)
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer { rotationY = 180f }
                                .padding(22.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "उ.",
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = InkBlack,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "उत्तर",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = InkBlack.copy(0.6f)
                                )
                            }
                            Text(
                                text = activeCard.answerHi,
                                style = MaterialTheme.typography.titleMedium,
                                color = InkBlack,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                text = "– प्रश्न देखने के लिए टैप करें",
                                style = MaterialTheme.typography.labelMedium,
                                color = InkBlack.copy(0.55f)
                            )
                        }
                    }
                }
            }

            // Bottom Action Buttons matching video 1:17-1:19
            if (!isFlipped) {
                Button(
                    onClick = { isFlipped = true },
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = FlashcardPurple,
                        contentColor = Color.White
                    ),
                    border = BorderStroke(1.5.dp, HairlineBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("flashcard_show_answer")
                ) {
                    Icon(Icons.Outlined.Visibility, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(R.string.show_answer),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = {
                            onMarkCard(activeCard.id, "review")
                            isFlipped = false
                            currentIndex = (currentIndex + 1) % deck.size
                        },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = ReviewRedBg,
                            contentColor = ReviewRedFg
                        ),
                        border = BorderStroke(1.5.dp, ReviewRedFg.copy(0.6f)),
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .testTag("flashcard_review_again")
                    ) {
                        Icon(Icons.Outlined.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.review_again),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Button(
                        onClick = {
                            onMarkCard(activeCard.id, "mastered")
                            isFlipped = false
                            currentIndex = (currentIndex + 1) % deck.size
                        },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CorrectGreenBg,
                            contentColor = CorrectGreenFg
                        ),
                        border = BorderStroke(1.5.dp, CorrectGreenFg.copy(0.6f)),
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .testTag("flashcard_got_it")
                    ) {
                        Icon(Icons.Outlined.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.got_it),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
        }
    }
}
