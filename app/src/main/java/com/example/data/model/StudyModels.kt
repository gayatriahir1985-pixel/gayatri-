package com.example.data.model

import androidx.compose.ui.graphics.Color

data class NcertBook(
    val id: String,
    val classNumber: Int,
    val subjectHi: String,
    val titleHi: String,
    val subtitleHi: String,
    val coverPrimary: Color,
    val coverSecondary: Color,
    val coverAccent: Color,
    val chapters: List<ChapterMeta>
)

data class ChapterMeta(
    val id: String,
    val bookId: String,
    val classNumber: Int,
    val subjectHi: String,
    val number: Int,
    val titleHi: String,
    val summaryHi: String,
    val keyTerms: List<Pair<String, String>>, // term -> short meaning
    val keyRuleOrFormula: String,
    val keyRuleExplainHi: String,
    val realLifeExampleHi: String,
    val durationLabel: String = "05:06",
    val podcastDurationLabel: String = "15:48"
)

data class VideoScene(
    val titleHi: String,
    val subtitleHi: String,
    val visualTag: String,
    val bulletsHi: List<String>,
    val narrationHi: String,
    val accentHex: Color
)

data class NoteSlide(
    val pageNumber: Int,
    val titleHi: String,
    val subtitleHi: String,
    val highlightBoxHi: String,
    val bulletsHi: List<String>,
    val tableRows: List<Triple<String, String, String>> = emptyList(),
    val takeawayHi: String
)

data class MindMapNode(
    val id: String,
    val titleHi: String,
    val subtitleHi: String,
    val color: Color,
    val children: List<MindMapNode> = emptyList()
)

data class FlashcardItem(
    val id: String,
    val questionHi: String,
    val answerHi: String
)

data class QuizQuestionItem(
    val id: String,
    val questionHi: String,
    val hintHi: String,
    val optionsHi: List<String>,
    val correctIndex: Int,
    val explanationHi: String
)

data class ChapterFullContent(
    val chapter: ChapterMeta,
    val videoScenes: List<VideoScene>,
    val noteSlides: List<NoteSlide>,
    val mindMapRoot: MindMapNode,
    val podcastSegments: List<String>,
    val flashcards: List<FlashcardItem>,
    val quizQuestions: List<QuizQuestionItem>
)

data class YouTubeLessonItem(
    val id: String,
    val subjectHi: String,
    val channelHi: String,
    val titleHi: String,
    val classLabelHi: String,
    val durationLabel: String,
    val linkedBookId: String,
    val linkedChapterId: String,
    val accentColor: Color
)
