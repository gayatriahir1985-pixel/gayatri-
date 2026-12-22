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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material.icons.outlined.Slideshow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.ChapterFullContent
import com.example.data.model.NoteSlide
import com.example.ui.components.CircularBackButton
import com.example.ui.components.paperDotGrid
import com.example.ui.theme.InkBlack
import com.example.ui.theme.NotesCyan
import com.example.ui.theme.NotesNavy
import com.example.ui.theme.NotesNavyLight
import com.example.ui.theme.NotesTeal
import com.example.ui.theme.PaperCream
import com.example.ui.theme.QuizGold
import com.example.ui.theme.ResumeCardWarm

@Composable
fun NotesScreen(
    content: ChapterFullContent,
    onBack: () -> Unit
) {
    val slides = content.noteSlides
    val listState = rememberLazyListState()
    var zoomScale by remember { mutableFloatStateOf(1f) }
    var presentMode by remember { mutableStateOf(false) }

    val currentPage by remember {
        derivedStateOf {
            (listState.firstVisibleItemIndex + 1).coerceIn(1, slides.size.coerceAtLeast(1))
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(if (presentMode) Color(0xFF0A1622) else PaperCream)
            .paperDotGrid(dotColor = if (presentMode) Color.Transparent else Color(0xFFDCD6C9)),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
        ) {
            // Top bar matching video 0:44
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CircularBackButton(
                    onClick = onBack,
                    containerColor = if (presentMode) Color.White.copy(0.14f) else Color(0xFFEDE8DE),
                    tint = if (presentMode) Color.White else InkBlack,
                    testTag = "notes_back_button"
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${content.chapter.number}. ${content.chapter.titleHi}",
                        style = MaterialTheme.typography.titleSmall,
                        color = if (presentMode) Color.White else InkBlack,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "कक्षा ${content.chapter.classNumber} | ${content.chapter.subjectHi}",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (presentMode) Color.White.copy(0.7f) else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (presentMode) NotesCyan else ResumeCardWarm,
                    border = BorderStroke(1.dp, InkBlack.copy(0.14f)),
                    modifier = Modifier
                        .height(48.dp)
                        .clip(RoundedCornerShape(50))
                        .clickable { presentMode = !presentMode }
                        .testTag("notes_present_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Slideshow,
                            contentDescription = null,
                            tint = InkBlack,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = if (presentMode) "सामान्य" else stringResource(R.string.present_cta),
                            style = MaterialTheme.typography.labelMedium,
                            color = InkBlack,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Infographic Notes Slides list
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 96.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                itemsIndexed(slides) { _, slide ->
                    VisualNoteSlideCard(
                        slide = slide,
                        fontScale = zoomScale
                    )
                }
            }
        }

        // Bottom-right floating zoom + page pill matching video 0:44-0:51
        Column(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(18.dp),
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                border = BorderStroke(1.dp, InkBlack.copy(0.14f)),
                shadowElevation = 4.dp
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clickable { zoomScale = (zoomScale + 0.1f).coerceAtMost(1.35f) }
                            .testTag("notes_zoom_in"),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Outlined.Add, contentDescription = "बड़ा करें", tint = InkBlack)
                    }
                    Text(
                        text = "${(zoomScale * 100).toInt()}%",
                        style = MaterialTheme.typography.labelSmall,
                        color = InkBlack,
                        fontWeight = FontWeight.Bold
                    )
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clickable { zoomScale = (zoomScale - 0.1f).coerceAtLeast(0.85f) }
                            .testTag("notes_zoom_out"),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Outlined.Remove, contentDescription = "छोटा करें", tint = InkBlack)
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(50),
                color = Color.White,
                border = BorderStroke(1.dp, InkBlack.copy(0.14f)),
                shadowElevation = 3.dp
            ) {
                Text(
                    text = "पेज $currentPage / ${slides.size}",
                    style = MaterialTheme.typography.labelMedium,
                    color = InkBlack,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                )
            }
        }
    }
}

@Composable
private fun VisualNoteSlideCard(
    slide: NoteSlide,
    fontScale: Float
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = NotesNavy,
        shadowElevation = 6.dp,
        border = BorderStroke(1.dp, NotesCyan.copy(alpha = 0.25f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(listOf(NotesNavy, NotesNavyLight, NotesNavy))
                )
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = NotesCyan.copy(alpha = 0.18f),
                    border = BorderStroke(1.dp, NotesCyan.copy(0.6f))
                ) {
                    Text(
                        text = "स्लाइड ${slide.pageNumber}",
                        style = MaterialTheme.typography.labelSmall,
                        color = NotesCyan,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                    )
                }
                Icon(
                    imageVector = Icons.Outlined.AutoAwesome,
                    contentDescription = null,
                    tint = QuizGold,
                    modifier = Modifier.size(18.dp)
                )
            }

            Text(
                text = slide.titleHi,
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontSize = (20f * fontScale).sp,
                    lineHeight = (28f * fontScale).sp
                ),
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = slide.subtitleHi,
                style = MaterialTheme.typography.labelLarge.copy(fontSize = (13f * fontScale).sp),
                color = NotesCyan
            )

            // Highlight banner box
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color.White.copy(alpha = 0.09f),
                border = BorderStroke(1.dp, NotesTeal.copy(0.6f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = slide.highlightBoxHi,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = (14.5f * fontScale).sp,
                        lineHeight = (22f * fontScale).sp
                    ),
                    color = Color.White,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(14.dp)
                )
            }

            if (slide.bulletsHi.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    slide.bulletsHi.forEach { bullet ->
                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 7.dp)
                                    .size(6.dp)
                                    .clip(CircleShape)
                                    .background(QuizGold)
                            )
                            Text(
                                text = bullet,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontSize = (14f * fontScale).sp,
                                    lineHeight = (21f * fontScale).sp
                                ),
                                color = Color.White.copy(alpha = 0.92f)
                            )
                        }
                    }
                }
            }

            // Optional comparison table matching video 0:49
            if (slide.tableRows.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF0A1D2F),
                    border = BorderStroke(1.dp, NotesCyan.copy(0.3f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(NotesTeal.copy(alpha = 0.35f))
                                .padding(10.dp)
                        ) {
                            Text("प्रकार", style = MaterialTheme.typography.labelSmall, color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                            Text("व्याख्या", style = MaterialTheme.typography.labelSmall, color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1.4f))
                            Text("उदाहरण", style = MaterialTheme.typography.labelSmall, color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                        }
                        slide.tableRows.forEach { row ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(10.dp),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(row.first, style = MaterialTheme.typography.labelSmall, color = QuizGold, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                                Text(row.second, style = MaterialTheme.typography.bodySmall, color = Color.White.copy(0.9f), modifier = Modifier.weight(1.4f))
                                Text(row.third, style = MaterialTheme.typography.bodySmall, color = NotesCyan, modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(2.dp))
            // Takeaway footer
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = QuizGold.copy(alpha = 0.16f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "मुख्य सीख: ${slide.takeawayHi}",
                    style = MaterialTheme.typography.labelMedium.copy(fontSize = (12.5f * fontScale).sp),
                    color = QuizGold,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}
