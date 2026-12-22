package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.StudentProfileEntity
import com.example.ui.components.CircularBackButton
import com.example.ui.components.paperDotGrid
import com.example.ui.theme.InkBlack
import com.example.ui.theme.PaperCream
import com.example.ui.theme.ProfileBlueBg
import com.example.ui.theme.ProfileBlueFg
import com.example.ui.theme.ProfileBtnBlue

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(
    profile: StudentProfileEntity?,
    onSaveProfile: (StudentProfileEntity) -> Unit,
    onBack: () -> Unit
) {
    val current = profile ?: StudentProfileEntity()
    var showEditDialog by remember { mutableStateOf(false) }
    var showBioDialog by remember { mutableStateOf(false) }
    var showAddSectionDialog by remember { mutableStateOf(false) }

    val customSections = remember(current.customSections) {
        current.customSections.split("\n").map { it.trim() }.filter { it.isNotEmpty() }
    }
    val exams = remember(current.targetExams) {
        current.targetExams.split(",").map { it.trim() }.filter { it.isNotEmpty() }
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
                .widthIn(max = 580.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Top bar matching video 1:40
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularBackButton(
                        onClick = onBack,
                        containerColor = ProfileBlueBg,
                        tint = ProfileBlueFg,
                        testTag = "profile_back_button"
                    )
                    Text(
                        text = stringResource(R.string.profile_title),
                        style = MaterialTheme.typography.headlineSmall,
                        color = InkBlack,
                        fontWeight = FontWeight.Bold
                    )
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = ProfileBlueBg,
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { showEditDialog = true }
                            .testTag("profile_edit_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Outlined.EditNote,
                                contentDescription = "प्रोफ़ाइल संपादित करें",
                                tint = ProfileBlueFg,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }
            }

            // Student avatar + highlighted intro sentence matching video 1:41
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_student_avatar_1797745860560),
                        contentDescription = stringResource(R.string.cd_student_avatar),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .border(2.dp, ProfileBlueBg, CircleShape)
                    )
                    FlowRow(
                        modifier = Modifier.weight(1f),
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("नमस्ते ! मेरा नाम", style = MaterialTheme.typography.bodyLarge, color = InkBlack)
                        ProfileHighlightPill(current.studentName)
                        Text("है और मैं", style = MaterialTheme.typography.bodyLarge, color = InkBlack)
                        ProfileHighlightPill(current.schoolName)
                        Text("में", style = MaterialTheme.typography.bodyLarge, color = InkBlack)
                        ProfileHighlightPill("कक्षा ${current.classNumber}")
                        Text("का छात्र हूँ और", style = MaterialTheme.typography.bodyLarge, color = InkBlack)
                        exams.forEach { exam ->
                            ProfileHighlightPill(exam)
                        }
                        Text("की तैयारी कर रहा हूँ।", style = MaterialTheme.typography.bodyLarge, color = InkBlack)
                    }
                }
            }

            // Dashed Bio Box matching video 1:40
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(Color.White.copy(alpha = 0.72f))
                        .drawBehind {
                            drawRoundRect(
                                color = Color(0xFFB5BAC2),
                                style = Stroke(
                                    width = 3f,
                                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f)
                                ),
                                cornerRadius = CornerRadius(18.dp.toPx(), 18.dp.toPx())
                            )
                        }
                        .clickable { showBioDialog = true }
                        .padding(vertical = 22.dp, horizontal = 20.dp)
                        .testTag("profile_bio_box"),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = current.bio.ifBlank { stringResource(R.string.add_bio_hint) },
                        style = MaterialTheme.typography.titleMedium,
                        color = if (current.bio.isBlank()) Color(0xFF7D828A) else InkBlack,
                        fontWeight = if (current.bio.isBlank()) FontWeight.SemiBold else FontWeight.Normal
                    )
                }
            }

            // Custom Added Sections
            items(customSections) { sectionText ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, InkBlack.copy(0.12f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(start = 16.dp, end = 6.dp, top = 8.dp, bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = sectionText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = InkBlack,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = {
                                val remaining = customSections.filterNot { it == sectionText }
                                onSaveProfile(current.copy(customSections = remaining.joinToString("\n")))
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.DeleteOutline,
                                contentDescription = "अनुभाग हटाएं",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // "+ नया अनुभाग जोड़ें" blue button matching video 1:40
            item {
                Button(
                    onClick = { showAddSectionDialog = true },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ProfileBtnBlue,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("profile_add_section_button")
                ) {
                    Icon(Icons.Outlined.Add, contentDescription = null)
                    Text(
                        text = "नया अनुभाग जोड़ें",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    if (showEditDialog) {
        var name by remember { mutableStateOf(current.studentName) }
        var school by remember { mutableStateOf(current.schoolName) }
        var classStr by remember { mutableStateOf(current.classNumber.toString()) }
        var examStr by remember { mutableStateOf(current.targetExams) }

        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("प्रोफ़ाइल संपादित करें") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("आपका नाम") }, singleLine = true)
                    OutlinedTextField(value = school, onValueChange = { school = it }, label = { Text("स्कूल का नाम") }, singleLine = true)
                    OutlinedTextField(value = classStr, onValueChange = { classStr = it.filter { c -> c.isDigit() } }, label = { Text("कक्षा (6-12)") }, singleLine = true)
                    OutlinedTextField(value = examStr, onValueChange = { examStr = it }, label = { Text("लक्ष्य परीक्षाएं (कॉमा से अलग करें)") }, singleLine = true)
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onSaveProfile(
                            current.copy(
                                studentName = name.trim().ifEmpty { current.studentName },
                                schoolName = school.trim().ifEmpty { current.schoolName },
                                classNumber = (classStr.toIntOrNull() ?: current.classNumber).coerceIn(6, 12),
                                targetExams = examStr.trim().ifEmpty { current.targetExams }
                            )
                        )
                        showEditDialog = false
                    }
                ) { Text(stringResource(R.string.action_save)) }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) { Text(stringResource(R.string.action_cancel)) }
            }
        )
    }

    if (showBioDialog) {
        var bio by remember { mutableStateOf(current.bio) }
        AlertDialog(
            onDismissRequest = { showBioDialog = false },
            title = { Text("अपना परिचय (Bio)") },
            text = {
                OutlinedTextField(
                    value = bio,
                    onValueChange = { bio = it },
                    label = { Text("अपनी रुचि या लक्ष्य लिखें") },
                    minLines = 3
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onSaveProfile(current.copy(bio = bio.trim()))
                        showBioDialog = false
                    }
                ) { Text(stringResource(R.string.action_save)) }
            },
            dismissButton = {
                TextButton(onClick = { showBioDialog = false }) { Text(stringResource(R.string.action_cancel)) }
            }
        )
    }

    if (showAddSectionDialog) {
        var sec by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showAddSectionDialog = false },
            title = { Text("नया अनुभाग जोड़ें") },
            text = {
                OutlinedTextField(
                    value = sec,
                    onValueChange = { sec = it },
                    label = { Text("जैसे: मेरा दैनिक लक्ष्य — 3 घंटे अध्ययन") },
                    minLines = 2
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (sec.isNotBlank()) {
                            val updated = (customSections + sec.trim()).joinToString("\n")
                            onSaveProfile(current.copy(customSections = updated))
                        }
                        showAddSectionDialog = false
                    }
                ) { Text("जोड़ें") }
            },
            dismissButton = {
                TextButton(onClick = { showAddSectionDialog = false }) { Text(stringResource(R.string.action_cancel)) }
            }
        )
    }
}

@Composable
private fun ProfileHighlightPill(text: String) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = ProfileBlueBg
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleSmall,
            color = ProfileBlueFg,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}
