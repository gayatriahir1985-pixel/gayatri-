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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ChapterFullContent
import com.example.ui.components.CircularBackButton
import com.example.ui.components.paperDotGrid
import com.example.ui.theme.BranchAmber
import com.example.ui.theme.BranchBlue
import com.example.ui.theme.BranchLavender
import com.example.ui.theme.BranchRose
import com.example.ui.theme.BranchSage
import com.example.ui.theme.InkBlack
import com.example.ui.theme.NotesCyan
import com.example.ui.theme.NotesNavy
import com.example.ui.theme.PaperCream

@Composable
fun PosterScreen(
    content: ChapterFullContent,
    onBack: () -> Unit
) {
    val ch = content.chapter
    var scale by remember { mutableFloatStateOf(1f) }
    val blockColors = listOf(BranchRose, BranchBlue, BranchSage, BranchLavender, BranchAmber)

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
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 92.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CircularBackButton(onClick = onBack, testTag = "poster_back_button")
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "अध्याय पोस्टर",
                            style = MaterialTheme.typography.titleMedium,
                            color = InkBlack,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = ch.titleHi,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // Full poster frame
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = Color.White,
                    border = BorderStroke(1.5.dp, InkBlack),
                    shadowElevation = 6.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Top Poster Header
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = NotesNavy,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "कक्षा ${ch.classNumber} • ${ch.subjectHi} • अध्याय ${ch.number}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = NotesCyan
                                )
                                Text(
                                    text = ch.titleHi,
                                    style = MaterialTheme.typography.headlineSmall.copy(
                                        fontSize = (21f * scale).sp
                                    ),
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = ch.summaryHi,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontSize = (13f * scale).sp
                                    ),
                                    color = Color.White.copy(alpha = 0.88f)
                                )
                            }
                        }

                        // Key Formula Highlight Block
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = Color(0xFFFFF4D6),
                            border = BorderStroke(1.dp, InkBlack.copy(0.2f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "मुख्य सूत्र / सिद्धांत",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = InkBlack.copy(0.7f),
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = ch.keyRuleOrFormula,
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontSize = (18f * scale).sp
                                    ),
                                    color = InkBlack,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = ch.keyRuleExplainHi,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontSize = (12.5f * scale).sp
                                    ),
                                    color = InkBlack.copy(0.8f)
                                )
                            }
                        }

                        // Concept grid blocks
                        val pairs = ch.keyTerms.chunked(2)
                        pairs.forEachIndexed { rowIdx, rowTerms ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                rowTerms.forEachIndexed { colIdx, term ->
                                    val bg = blockColors[(rowIdx * 2 + colIdx) % blockColors.size]
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = bg,
                                        border = BorderStroke(1.dp, InkBlack.copy(0.14f)),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(12.dp),
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Text(
                                                text = term.first,
                                                style = MaterialTheme.typography.titleSmall.copy(
                                                    fontSize = (13.5f * scale).sp
                                                ),
                                                color = InkBlack,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = term.second,
                                                style = MaterialTheme.typography.bodySmall.copy(
                                                    fontSize = (12f * scale).sp
                                                ),
                                                color = InkBlack.copy(0.85f)
                                            )
                                        }
                                    }
                                }
                                if (rowTerms.size == 1) Spacer(modifier = Modifier.weight(1f))
                            }
                        }

                        // Real life example strip
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = BranchSage,
                            border = BorderStroke(1.dp, InkBlack.copy(0.16f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = "दैनिक जीवन में उपयोग",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = InkBlack,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = ch.realLifeExampleHi,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontSize = (13.5f * scale).sp
                                    ),
                                    color = InkBlack
                                )
                            }
                        }
                    }
                }
            }
        }

        // Zoom controls
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Color.White,
            border = BorderStroke(1.dp, InkBlack.copy(0.14f)),
            shadowElevation = 4.dp,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(18.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clickable { scale = (scale - 0.1f).coerceAtLeast(0.85f) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Outlined.Remove, contentDescription = "छोटा करें", tint = InkBlack)
                }
                Text(
                    text = "${(scale * 100).toInt()}%",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = InkBlack
                )
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clickable { scale = (scale + 0.1f).coerceAtMost(1.3f) },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Outlined.Add, contentDescription = "बड़ा करें", tint = InkBlack)
                }
            }
        }
    }
}
