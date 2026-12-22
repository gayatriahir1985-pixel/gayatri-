package com.example.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.CenterFocusStrong
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.ChapterFullContent
import com.example.data.model.MindMapNode
import com.example.ui.components.CircularBackButton
import com.example.ui.components.paperDotGrid
import com.example.ui.theme.InkBlack
import com.example.ui.theme.InkBrown
import com.example.ui.theme.PaperCream
import kotlinx.coroutines.launch

@Composable
fun MindMapScreen(
    content: ChapterFullContent,
    onBack: () -> Unit
) {
    val root = content.mindMapRoot
    val totalConcepts = remember(root) {
        1 + root.children.size + root.children.sumOf { it.children.size }
    }
    var expandedIds by remember(root) { mutableStateOf(setOf<String>()) }
    var zoom by remember { mutableFloatStateOf(1f) }
    val hScroll = rememberScrollState()
    val vScroll = rememberScrollState()
    val scope = rememberCoroutineScope()

    val visibleConcepts = 1 + root.children.size +
        root.children.filter { expandedIds.contains(it.id) }.sumOf { it.children.size }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PaperCream)
            .paperDotGrid()
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top bar matching video 0:54
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CircularBackButton(onClick = onBack, testTag = "mindmap_back_button")
                Column(modifier = Modifier.weight(1f)) {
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
            }

            // Counter & Expand/Collapse bar matching video 0:54
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "$visibleConcepts / $totalConcepts अवधारणाएं",
                    style = MaterialTheme.typography.labelLarge,
                    color = InkBrown
                )
                Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    Text(
                        text = stringResource(R.string.expand_all),
                        style = MaterialTheme.typography.labelLarge,
                        color = InkBlack,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable {
                                expandedIds = root.children.map { it.id }.toSet()
                            }
                            .padding(horizontal = 8.dp, vertical = 6.dp)
                            .testTag("mindmap_expand_all")
                    )
                    Text(
                        text = stringResource(R.string.collapse_all),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { expandedIds = emptySet() }
                            .padding(horizontal = 8.dp, vertical = 6.dp)
                            .testTag("mindmap_collapse_all")
                    )
                }
            }

            // Scrollable interactive branching tree canvas
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .horizontalScroll(hScroll)
                    .verticalScroll(vScroll)
                    .padding(start = 18.dp, end = 64.dp, top = 24.dp, bottom = 96.dp)
            ) {
                Row(
                    modifier = Modifier
                        .graphicsLayer {
                            scaleX = zoom
                            scaleY = zoom
                        }
                        .animateContentSize(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Root Node Card matching video 0:54
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color.White,
                        border = BorderStroke(2.dp, Color(0xFF7B5A3C)),
                        shadowElevation = 4.dp,
                        modifier = Modifier
                            .width(156.dp)
                            .clickable {
                                expandedIds = if (expandedIds.size == root.children.size) {
                                    emptySet()
                                } else {
                                    root.children.map { it.id }.toSet()
                                }
                            }
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = root.color,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "अध्याय ${content.chapter.number}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = InkBlack,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Text(
                                text = root.titleHi,
                                style = MaterialTheme.typography.titleSmall,
                                color = InkBlack,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = root.subtitleHi,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Connecting stem lines + Branch rows
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.padding(start = 2.dp)
                    ) {
                        root.children.forEach { branch ->
                            val isExpanded = expandedIds.contains(branch.id)
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Smooth Bezier curve from root to branch
                                Canvas(
                                    modifier = Modifier
                                        .width(34.dp)
                                        .height(24.dp)
                                ) {
                                    val path = Path().apply {
                                        moveTo(0f, size.height / 2f)
                                        cubicTo(
                                            size.width * 0.5f, size.height / 2f,
                                            size.width * 0.5f, size.height / 2f,
                                            size.width, size.height / 2f
                                        )
                                    }
                                    drawPath(
                                        path = path,
                                        color = Color(0xFF9C8B7A),
                                        style = Stroke(width = 3f)
                                    )
                                }

                                MindMapBranchNode(
                                    node = branch,
                                    isExpanded = isExpanded,
                                    onClick = {
                                        expandedIds = if (isExpanded) {
                                            expandedIds - branch.id
                                        } else {
                                            expandedIds + branch.id
                                        }
                                    }
                                )

                                // Expanded children column matching video 1:00-1:06
                                if (isExpanded && branch.children.isNotEmpty()) {
                                    Column(
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        branch.children.forEach { child ->
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Canvas(
                                                    modifier = Modifier
                                                        .width(26.dp)
                                                        .height(20.dp)
                                                ) {
                                                    drawLine(
                                                        color = Color(0xFF9C8B7A),
                                                        start = androidx.compose.ui.geometry.Offset(0f, size.height / 2f),
                                                        end = androidx.compose.ui.geometry.Offset(size.width, size.height / 2f),
                                                        strokeWidth = 2.5f
                                                    )
                                                }
                                                Surface(
                                                    shape = RoundedCornerShape(14.dp),
                                                    color = child.color,
                                                    border = BorderStroke(1.dp, InkBlack.copy(0.22f)),
                                                    modifier = Modifier.width(196.dp)
                                                ) {
                                                    Column(modifier = Modifier.padding(10.dp)) {
                                                        Text(
                                                            text = child.titleHi,
                                                            style = MaterialTheme.typography.labelLarge,
                                                            color = InkBlack,
                                                            fontWeight = FontWeight.Bold
                                                        )
                                                        Text(
                                                            text = child.subtitleHi,
                                                            style = MaterialTheme.typography.bodySmall,
                                                            color = InkBlack.copy(0.82f)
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
                }
            }
        }

        // Bottom-right floating zoom & center controls matching video 0:54
        Surface(
            shape = RoundedCornerShape(50),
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
                        .clickable { zoom = (zoom - 0.1f).coerceAtLeast(0.7f) }
                        .testTag("mindmap_zoom_out"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Outlined.Remove, contentDescription = "छोटा करें", tint = InkBlack)
                }
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clickable { zoom = (zoom + 0.1f).coerceAtMost(1.35f) }
                        .testTag("mindmap_zoom_in"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Outlined.Add, contentDescription = "बड़ा करें", tint = InkBlack)
                }
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clickable {
                            zoom = 1f
                            scope.launch {
                                hScroll.animateScrollTo(0)
                                vScroll.animateScrollTo(0)
                            }
                        }
                        .testTag("mindmap_recenter"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Outlined.CenterFocusStrong, contentDescription = "केंद्र में लाएं", tint = InkBlack)
                }
            }
        }
    }
}

@Composable
private fun MindMapBranchNode(
    node: MindMapNode,
    isExpanded: Boolean,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = node.color,
        border = BorderStroke(
            width = if (isExpanded) 1.8.dp else 1.dp,
            color = if (isExpanded) InkBlack else InkBlack.copy(0.2f)
        ),
        shadowElevation = if (isExpanded) 4.dp else 1.dp,
        modifier = Modifier
            .width(184.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("mindmap_node_${node.id}")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = node.titleHi,
                    style = MaterialTheme.typography.titleSmall,
                    color = InkBlack,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isExpanded) "बंद करने के लिए टैप करें" else "${node.children.size} विचार देखने हेतु टैप करें",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = InkBlack.copy(0.7f)
                )
            }
            Spacer(modifier = Modifier.width(6.dp))
            Surface(
                shape = CircleShape,
                color = if (isExpanded) InkBlack else Color.White.copy(0.72f),
                modifier = Modifier.size(28.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = if (isExpanded) "−" else "+${node.children.size}",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = if (isExpanded) Color.White else InkBlack,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
