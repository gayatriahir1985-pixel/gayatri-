package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.catalog.ChapterContentFactory
import com.example.data.catalog.OtherClassesCatalog
import com.example.ui.StudyViewModel
import com.example.ui.screens.BookChaptersScreen
import com.example.ui.screens.BookshelfScreen
import com.example.ui.screens.ChapterHubScreen
import com.example.ui.screens.ExploreWorldsScreen
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.MindMapScreen
import com.example.ui.screens.NotesScreen
import com.example.ui.screens.PodcastScreen
import com.example.ui.screens.PosterScreen
import com.example.ui.screens.PracticeWorldScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.VideoLessonScreen
import com.example.ui.screens.YouTubeWorldScreen
import com.example.ui.theme.AdhyayanTheme

const val ROUTE_HOME = "home"
const val ROUTE_PROFILE = "profile"
const val ROUTE_PRACTICE_WORLD = "practice_world"
const val ROUTE_YOUTUBE_WORLD = "youtube_world"
const val ROUTE_BOOKSHELF = "bookshelf"
const val ROUTE_BOOK_CHAPTERS = "book_chapters/{bookId}"
const val ROUTE_CHAPTER_HUB = "chapter_hub/{chapterId}"
const val ROUTE_VIDEO = "video/{chapterId}"
const val ROUTE_NOTES = "notes/{chapterId}"
const val ROUTE_POSTER = "poster/{chapterId}"
const val ROUTE_MINDMAP = "mindmap/{chapterId}"
const val ROUTE_PODCAST = "podcast/{chapterId}"
const val ROUTE_FLASHCARDS = "flashcards/{chapterId}"
const val ROUTE_QUIZ = "quiz/{chapterId}"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AdhyayanTheme {
                AdhyayanApp()
            }
        }
    }
}

@Composable
fun AdhyayanApp(viewModel: StudyViewModel = viewModel()) {
    val navController = rememberNavController()
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val lastRead by viewModel.lastRead.collectAsStateWithLifecycle()
    val selectedClass by viewModel.selectedClass.collectAsStateWithLifecycle()
    val quizScores by viewModel.quizScores.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        NavHost(
            navController = navController,
            startDestination = ROUTE_HOME
        ) {
            composable(ROUTE_HOME) {
                ExploreWorldsScreen(
                    profile = profile,
                    onOpenProfile = { navController.navigate(ROUTE_PROFILE) },
                    onOpenPracticeWorld = { navController.navigate(ROUTE_PRACTICE_WORLD) },
                    onOpenYouTubeWorld = { navController.navigate(ROUTE_YOUTUBE_WORLD) },
                    onOpenNcertWorld = { navController.navigate(ROUTE_BOOKSHELF) }
                )
            }

            composable(ROUTE_PROFILE) {
                ProfileScreen(
                    profile = profile,
                    onSaveProfile = viewModel::saveProfile,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(ROUTE_PRACTICE_WORLD) {
                PracticeWorldScreen(
                    recentScores = quizScores,
                    onStartChapterQuiz = { chId ->
                        navController.navigate("quiz/$chId")
                    },
                    onStartChapterFlashcards = { chId ->
                        navController.navigate("flashcards/$chId")
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(ROUTE_YOUTUBE_WORLD) {
                YouTubeWorldScreen(
                    bookmarks = bookmarks,
                    onPlayLesson = { chId ->
                        navController.navigate("video/$chId")
                    },
                    onToggleBookmark = viewModel::toggleBookmark,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(ROUTE_BOOKSHELF) {
                BookshelfScreen(
                    selectedClass = selectedClass,
                    lastRead = lastRead,
                    onSelectClass = viewModel::selectClass,
                    onResumeClick = { _, chapterId ->
                        navController.navigate("chapter_hub/$chapterId")
                    },
                    onBookClick = { book ->
                        navController.navigate("book_chapters/${book.id}")
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = ROUTE_BOOK_CHAPTERS,
                arguments = listOf(navArgument("bookId") { type = NavType.StringType })
            ) { entry ->
                val bookId = entry.arguments?.getString("bookId") ?: "c9_science"
                val book = remember(bookId) { OtherClassesCatalog.findBook(bookId) }
                BookChaptersScreen(
                    book = book,
                    lastReadChapterId = lastRead?.chapterId,
                    onChapterClick = { chapter ->
                        viewModel.saveLastRead(
                            classNumber = chapter.classNumber,
                            bookId = chapter.bookId,
                            chapterId = chapter.id,
                            modeLabelHi = "अध्ययन जारी रखें"
                        )
                        navController.navigate("chapter_hub/${chapter.id}")
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = ROUTE_CHAPTER_HUB,
                arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
            ) { entry ->
                val chapterId = entry.arguments?.getString("chapterId") ?: "c9_sci_1"
                val chapter = remember(chapterId) { OtherClassesCatalog.findChapter(chapterId) }
                ChapterHubScreen(
                    chapter = chapter,
                    onOpenVideo = {
                        viewModel.saveLastRead(chapter.classNumber, chapter.bookId, chapter.id, "वीडियो जारी रखें")
                        navController.navigate("video/${chapter.id}")
                    },
                    onOpenNotes = {
                        viewModel.saveLastRead(chapter.classNumber, chapter.bookId, chapter.id, "नोट्स जारी रखें")
                        navController.navigate("notes/${chapter.id}")
                    },
                    onOpenPoster = {
                        viewModel.saveLastRead(chapter.classNumber, chapter.bookId, chapter.id, "पोस्टर जारी रखें")
                        navController.navigate("poster/${chapter.id}")
                    },
                    onOpenMindMap = {
                        viewModel.saveLastRead(chapter.classNumber, chapter.bookId, chapter.id, "माइंड मैप जारी रखें")
                        navController.navigate("mindmap/${chapter.id}")
                    },
                    onOpenPodcast = {
                        viewModel.saveLastRead(chapter.classNumber, chapter.bookId, chapter.id, "पॉडकास्ट जारी रखें")
                        navController.navigate("podcast/${chapter.id}")
                    },
                    onOpenFlashcards = {
                        viewModel.saveLastRead(chapter.classNumber, chapter.bookId, chapter.id, "फ्लैशकार्ड जारी रखें")
                        navController.navigate("flashcards/${chapter.id}")
                    },
                    onOpenQuiz = {
                        viewModel.saveLastRead(chapter.classNumber, chapter.bookId, chapter.id, "क्विज़ जारी रखें")
                        navController.navigate("quiz/${chapter.id}")
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = ROUTE_VIDEO,
                arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
            ) { entry ->
                val chapterId = entry.arguments?.getString("chapterId") ?: "c9_sci_1"
                val content = remember(chapterId) {
                    ChapterContentFactory.build(OtherClassesCatalog.findChapter(chapterId))
                }
                VideoLessonScreen(content = content, onBack = { navController.popBackStack() })
            }

            composable(
                route = ROUTE_NOTES,
                arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
            ) { entry ->
                val chapterId = entry.arguments?.getString("chapterId") ?: "c9_sci_1"
                val content = remember(chapterId) {
                    ChapterContentFactory.build(OtherClassesCatalog.findChapter(chapterId))
                }
                NotesScreen(content = content, onBack = { navController.popBackStack() })
            }

            composable(
                route = ROUTE_POSTER,
                arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
            ) { entry ->
                val chapterId = entry.arguments?.getString("chapterId") ?: "c9_sci_1"
                val content = remember(chapterId) {
                    ChapterContentFactory.build(OtherClassesCatalog.findChapter(chapterId))
                }
                PosterScreen(content = content, onBack = { navController.popBackStack() })
            }

            composable(
                route = ROUTE_MINDMAP,
                arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
            ) { entry ->
                val chapterId = entry.arguments?.getString("chapterId") ?: "c9_sci_1"
                val content = remember(chapterId) {
                    ChapterContentFactory.build(OtherClassesCatalog.findChapter(chapterId))
                }
                MindMapScreen(content = content, onBack = { navController.popBackStack() })
            }

            composable(
                route = ROUTE_PODCAST,
                arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
            ) { entry ->
                val chapterId = entry.arguments?.getString("chapterId") ?: "c9_sci_1"
                val content = remember(chapterId) {
                    ChapterContentFactory.build(OtherClassesCatalog.findChapter(chapterId))
                }
                PodcastScreen(content = content, onBack = { navController.popBackStack() })
            }

            composable(
                route = ROUTE_FLASHCARDS,
                arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
            ) { entry ->
                val chapterId = entry.arguments?.getString("chapterId") ?: "c9_sci_1"
                val content = remember(chapterId) {
                    ChapterContentFactory.build(OtherClassesCatalog.findChapter(chapterId))
                }
                val progressFlow = remember(chapterId) { viewModel.observeFlashcardProgress(chapterId) }
                val progress by progressFlow.collectAsStateWithLifecycle(initialValue = emptyList())
                FlashcardsScreen(
                    content = content,
                    progressList = progress,
                    onMarkCard = { cardId, status -> viewModel.markFlashcard(cardId, chapterId, status) },
                    onResetProgress = { viewModel.resetFlashcards(chapterId) },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = ROUTE_QUIZ,
                arguments = listOf(navArgument("chapterId") { type = NavType.StringType })
            ) { entry ->
                val chapterId = entry.arguments?.getString("chapterId") ?: "c9_sci_1"
                val content = remember(chapterId) {
                    ChapterContentFactory.build(OtherClassesCatalog.findChapter(chapterId))
                }
                QuizScreen(
                    content = content,
                    onQuizCompleted = { score, total ->
                        viewModel.saveQuizScore(
                            chapterId = content.chapter.id,
                            chapterTitleHi = content.chapter.titleHi,
                            subjectHi = content.chapter.subjectHi,
                            score = score,
                            total = total
                        )
                    },
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
