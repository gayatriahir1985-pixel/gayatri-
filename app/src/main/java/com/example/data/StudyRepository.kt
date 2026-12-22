package com.example.data

import com.example.data.local.FlashcardProgressEntity
import com.example.data.local.LastReadEntity
import com.example.data.local.QuizScoreEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.StudyDao
import com.example.data.local.VideoBookmarkEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class StudyRepository(private val dao: StudyDao) {

    val profile: Flow<StudentProfileEntity?> = dao.observeProfile()
    val lastRead: Flow<LastReadEntity?> = dao.observeLastRead()
    val quizScores: Flow<List<QuizScoreEntity>> = dao.observeQuizScores()
    val bookmarks: Flow<List<VideoBookmarkEntity>> = dao.observeBookmarks()

    fun observeFlashcardProgress(chapterId: String): Flow<List<FlashcardProgressEntity>> =
        dao.observeFlashcardProgress(chapterId)

    suspend fun ensureSeeded() {
        if (dao.observeProfile().firstOrNull() == null) {
            dao.upsertProfile(StudentProfileEntity())
        }
        if (dao.observeLastRead().firstOrNull() == null) {
            dao.upsertLastRead(LastReadEntity())
        }
    }

    suspend fun saveProfile(profile: StudentProfileEntity) = dao.upsertProfile(profile)

    suspend fun saveLastRead(
        classNumber: Int,
        bookId: String,
        chapterId: String,
        modeLabelHi: String
    ) {
        dao.upsertLastRead(
            LastReadEntity(
                id = 1,
                classNumber = classNumber,
                bookId = bookId,
                chapterId = chapterId,
                lastModeLabelHi = modeLabelHi,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun markFlashcard(cardId: String, chapterId: String, status: String) {
        dao.upsertFlashcardProgress(FlashcardProgressEntity(cardId, chapterId, status))
    }

    suspend fun resetChapterFlashcards(chapterId: String) =
        dao.clearChapterFlashcards(chapterId)

    suspend fun recordQuizScore(
        chapterId: String,
        chapterTitleHi: String,
        subjectHi: String,
        score: Int,
        total: Int
    ) {
        dao.insertQuizScore(
            QuizScoreEntity(
                chapterId = chapterId,
                chapterTitleHi = chapterTitleHi,
                subjectHi = subjectHi,
                score = score,
                total = total
            )
        )
    }

    suspend fun toggleBookmark(videoId: String, currentlySaved: Boolean) {
        if (currentlySaved) dao.removeBookmark(videoId)
        else dao.addBookmark(VideoBookmarkEntity(videoId))
    }
}
