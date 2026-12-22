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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.catalog.OtherClassesCatalog
import com.example.data.local.VideoBookmarkEntity
import com.example.ui.components.CircularBackButton
import com.example.ui.components.paperDotGrid
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.InkBlack
import com.example.ui.theme.PaperCream
import com.example.ui.theme.PaperSoft
import com.example.ui.theme.YouTubeBlush
import com.example.ui.theme.YouTubeRed

@Composable
fun YouTubeWorldScreen(
    bookmarks: List<VideoBookmarkEntity>,
    onPlayLesson: (chapterId: String) -> Unit,
    onToggleBookmark: (videoId: String, currentlySaved: Boolean) -> Unit,
    onBack: () -> Unit
) {
    val allLessons = OtherClassesCatalog.youtubeLessons
    val subjects = listOf("सभी", "विज्ञान", "गणित", "भौतिक विज्ञान", "रसायन विज्ञान", "सामाजिक विज्ञान", "सहेजे गए")
    var activeFilter by remember { mutableStateOf("सभी") }
    val savedIds = remember(bookmarks) { bookmarks.map { it.videoId }.toSet() }

    val filtered = remember(activeFilter, savedIds) {
        when (activeFilter) {
            "सभी" -> allLessons
            "सहेजे गए" -> allLessons.filter { savedIds.contains(it.id) }
            else -> allLessons.filter { it.subjectHi == activeFilter }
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
                .widthIn(max = 600.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularBackButton(onClick = onBack, testTag = "youtube_back_button")
                    Column {
                        Text(
                            text = stringResource(R.string.youtube_world_title),
                            style = MaterialTheme.typography.headlineSmall,
                            color = InkBlack,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "बिना किसी विज्ञापन या भटकाव के पढ़ाई करें",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(subjects) { subject ->
                        val selected = activeFilter == subject
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (selected) InkBlack else PaperSoft,
                            modifier = Modifier
                                .height(48.dp)
                                .clip(RoundedCornerShape(50))
                                .clickable { activeFilter = subject }
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            ) {
                                Text(
                                    text = subject,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (selected) Color.White else InkBlack
                                )
                            }
                        }
                    }
                }
            }

            if (filtered.isEmpty()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = YouTubeBlush,
                        border = BorderStroke(1.dp, InkBlack.copy(0.16f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                    ) {
                        Text(
                            text = "अभी कोई वीडियो सहेजा नहीं गया है। किसी भी वीडियो के बुकमार्क आइकन पर टैप करें।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkBlack,
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                }
            } else {
                items(filtered, key = { it.id }) { item ->
                    val isSaved = savedIds.contains(item.id)
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White,
                        border = BorderStroke(1.4.dp, HairlineBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { onPlayLesson(item.linkedChapterId) }
                            .testTag("youtube_lesson_${item.id}")
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(148.dp)
                                    .background(item.accentColor)
                                    .padding(14.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = InkBlack.copy(0.8f),
                                    modifier = Modifier.align(Alignment.TopStart)
                                ) {
                                    Text(
                                        text = item.classLabelHi,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = YouTubeRed,
                                    border = BorderStroke(1.5.dp, Color.White),
                                    modifier = Modifier
                                        .size(width = 64.dp, height = 46.dp)
                                        .align(Alignment.Center)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = Color.White, modifier = Modifier.size(30.dp))
                                    }
                                }
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = InkBlack.copy(0.84f),
                                    modifier = Modifier.align(Alignment.BottomEnd)
                                ) {
                                    Text(
                                        text = item.durationLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 16.dp, end = 6.dp, top = 12.dp, bottom = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = item.titleHi,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = InkBlack,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "${item.channelHi} • ${item.subjectHi}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                IconButton(
                                    onClick = { onToggleBookmark(item.id, isSaved) },
                                    modifier = Modifier.testTag("youtube_bookmark_${item.id}")
                                ) {
                                    Icon(
                                        imageVector = if (isSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                        contentDescription = "बुकमार्क करें",
                                        tint = if (isSaved) YouTubeRed else InkBlack
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
