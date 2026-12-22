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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.catalog.OtherClassesCatalog
import com.example.data.local.LastReadEntity
import com.example.data.model.NcertBook
import com.example.ui.components.CircularBackButton
import com.example.ui.components.NcertBookCover
import com.example.ui.components.WoodenShelfPlank
import com.example.ui.components.paperDotGrid
import com.example.ui.theme.InkBlack
import com.example.ui.theme.InkBrown
import com.example.ui.theme.PaperCream
import com.example.ui.theme.PaperSoft
import com.example.ui.theme.ResumeCardWarm

@Composable
fun BookshelfScreen(
    selectedClass: Int,
    lastRead: LastReadEntity?,
    onSelectClass: (Int) -> Unit,
    onResumeClick: (bookId: String, chapterId: String) -> Unit,
    onBookClick: (NcertBook) -> Unit,
    onBack: () -> Unit
) {
    val books = OtherClassesCatalog.booksByClass[selectedClass].orEmpty()
    val resumeBook = OtherClassesCatalog.findBook(lastRead?.bookId ?: "c9_science")
    val resumeChapter = OtherClassesCatalog.findChapter(lastRead?.chapterId ?: "c9_sci_1")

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
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Top Header
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 14.dp)
                ) {
                    CircularBackButton(onClick = onBack, testTag = "bookshelf_back")
                    Text(
                        text = stringResource(R.string.my_bookshelf),
                        style = MaterialTheme.typography.headlineSmall,
                        color = InkBlack,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }

            // Class selector pills
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(OtherClassesCatalog.allClasses) { classNum ->
                        val selected = selectedClass == classNum
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (selected) InkBlack else PaperSoft,
                            modifier = Modifier
                                .height(48.dp)
                                .clip(RoundedCornerShape(50))
                                .clickable { onSelectClass(classNum) }
                                .testTag("class_pill_$classNum")
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 18.dp)
                            ) {
                                Text(
                                    text = "कक्षा $classNum",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (selected) Color.White else InkBlack
                                )
                            }
                        }
                    }
                }
            }

            // Resume Reading Card matching video 0:03
            item {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(1.dp, InkBlack.copy(alpha = 0.08f)),
                    color = ResumeCardWarm,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .testTag("bookshelf_resume_card")
                ) {
                    Box(
                        modifier = Modifier.background(
                            Brush.horizontalGradient(
                                colors = listOf(ResumeCardWarm, Color(0xFFFBF7F1))
                            )
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = resumeBook.subjectHi.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = InkBrown.copy(alpha = 0.72f),
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = resumeBook.titleHi,
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = InkBlack,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "अंतिम पढ़ा: कक्षा ${resumeChapter.classNumber} • अध्याय ${resumeChapter.number}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkBrown
                                )
                                Text(
                                    text = lastRead?.lastModeLabelHi ?: "पॉडकास्ट जारी रखें",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = InkBrown.copy(alpha = 0.8f)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Button(
                                    onClick = { onResumeClick(resumeBook.id, resumeChapter.id) },
                                    shape = RoundedCornerShape(50),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = InkBrown,
                                        contentColor = Color.White
                                    ),
                                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                                    modifier = Modifier
                                        .height(48.dp)
                                        .testTag("bookshelf_resume_button")
                                ) {
                                    Text(
                                        text = stringResource(R.string.resume_cta),
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(
                                        imageVector = Icons.Filled.PlayArrow,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            NcertBookCover(
                                book = resumeBook,
                                modifier = Modifier
                                    .width(86.dp)
                                    .height(122.dp)
                                    .rotate(4f)
                            )
                        }
                    }
                }
            }

            // Wooden Bookshelf 2-column rows matching video 0:04-0:05
            val chunked = books.chunked(2)
            items(chunked) { rowBooks ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    rowBooks.forEach { book ->
                        BookshelfItem(
                            book = book,
                            onClick = { onBookClick(book) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (rowBooks.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun BookshelfItem(
    book: NcertBook,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .testTag("book_item_${book.id}"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            NcertBookCover(
                book = book,
                modifier = Modifier
                    .width(118.dp)
                    .height(166.dp)
            )
        }
        WoodenShelfPlank()
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = book.titleHi,
            style = MaterialTheme.typography.titleSmall,
            color = InkBlack,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = "${book.subjectHi} • ${book.chapters.size} अध्याय",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}
