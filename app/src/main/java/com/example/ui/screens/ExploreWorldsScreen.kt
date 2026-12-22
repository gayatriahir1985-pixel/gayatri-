package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.StudentProfileEntity
import com.example.ui.components.CrossedSwordsArtwork
import com.example.ui.components.NcertBookIconArtwork
import com.example.ui.components.YouTubePlayArtwork
import com.example.ui.components.paperDotGrid
import com.example.ui.theme.HairlineBorder
import com.example.ui.theme.InkBlack
import com.example.ui.theme.NcertSage
import com.example.ui.theme.PaperCream
import com.example.ui.theme.PracticeBlue
import com.example.ui.theme.YouTubeBlush
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ExploreWorldsScreen(
    profile: StudentProfileEntity?,
    onOpenProfile: () -> Unit,
    onOpenPracticeWorld: () -> Unit,
    onOpenYouTubeWorld: () -> Unit,
    onOpenNcertWorld: () -> Unit
) {
    val name = profile?.studentName?.ifBlank { "आयुष अहिरवार" } ?: "आयुष अहिरवार"
    val todayHi = remember {
        SimpleDateFormat("d MMMM", Locale("hi", "IN")).format(Date())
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
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Top greeting bar matching video 0:00
            item {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_student_avatar_1797745860560),
                        contentDescription = stringResource(R.string.cd_student_avatar),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(56.dp)
                            .align(Alignment.CenterStart)
                            .clip(CircleShape)
                            .border(1.5.dp, HairlineBorder, CircleShape)
                            .clickable(onClick = onOpenProfile)
                            .testTag("home_avatar_profile_button")
                    )

                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(horizontal = 64.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "नमस्ते, $name",
                            style = MaterialTheme.typography.titleLarge,
                            color = InkBlack,
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "आज $todayHi",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // Editorial heading
            item {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = stringResource(R.string.explore_worlds),
                    style = MaterialTheme.typography.displayMedium,
                    color = InkBlack,
                    fontWeight = FontWeight.Bold
                )
            }

            // 1. Practice World Card
            item {
                WorldCard(
                    titleHi = stringResource(R.string.practice_world_title),
                    subtitleHi = stringResource(R.string.practice_world_sub),
                    backgroundColor = PracticeBlue,
                    testTag = "world_card_practice",
                    onClick = onOpenPracticeWorld,
                    artwork = {
                        CrossedSwordsArtwork(modifier = Modifier.size(96.dp))
                    }
                )
            }

            // 2. YouTube World Card
            item {
                WorldCard(
                    titleHi = stringResource(R.string.youtube_world_title),
                    subtitleHi = stringResource(R.string.youtube_world_sub),
                    backgroundColor = YouTubeBlush,
                    testTag = "world_card_youtube",
                    onClick = onOpenYouTubeWorld,
                    artwork = {
                        YouTubePlayArtwork(modifier = Modifier.size(96.dp))
                    }
                )
            }

            // 3. NCERT World Card
            item {
                WorldCard(
                    titleHi = stringResource(R.string.ncert_world_title),
                    subtitleHi = stringResource(R.string.ncert_world_sub),
                    backgroundColor = NcertSage,
                    testTag = "world_card_ncert",
                    onClick = onOpenNcertWorld,
                    artwork = {
                        NcertBookIconArtwork(modifier = Modifier.size(96.dp))
                    }
                )
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun WorldCard(
    titleHi: String,
    subtitleHi: String,
    backgroundColor: Color,
    testTag: String,
    onClick: () -> Unit,
    artwork: @Composable () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = backgroundColor,
        border = BorderStroke(1.6.dp, HairlineBorder),
        shadowElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .height(152.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onClick)
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = InkBlack
                ) {
                    Text(
                        text = stringResource(R.string.live_now),
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = titleHi,
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.2.sp
                    ),
                    color = InkBlack,
                    maxLines = 2
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = subtitleHi,
                    style = MaterialTheme.typography.labelMedium,
                    color = InkBlack.copy(alpha = 0.78f),
                    maxLines = 2
                )
            }
            Spacer(modifier = Modifier.padding(horizontal = 4.dp))
            artwork()
        }
    }
}
