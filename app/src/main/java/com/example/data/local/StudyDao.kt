package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyDao {

    @Query("SELECT * FROM student_profile WHERE id = 1")
    fun observeProfile(): Flow<StudentProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: StudentProfileEntity)

    @Query("SELECT * FROM last_read WHERE id = 1")
    fun observeLastRead(): Flow<LastReadEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLastRead(lastRead: LastReadEntity)

    @Query("SELECT * FROM flashcard_progress WHERE chapterId = :chapterId")
    fun observeFlashcardProgress(chapterId: String): Flow<List<FlashcardProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFlashcardProgress(progress: FlashcardProgressEntity)

    @Query("DELETE FROM flashcard_progress WHERE chapterId = :chapterId")
    suspend fun clearChapterFlashcards(chapterId: String)

    @Query("SELECT * FROM quiz_scores ORDER BY completedAt DESC LIMIT 20")
    fun observeQuizScores(): Flow<List<QuizScoreEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizScore(score: QuizScoreEntity)

    @Query("SELECT * FROM video_bookmarks")
    fun observeBookmarks(): Flow<List<VideoBookmarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addBookmark(bookmark: VideoBookmarkEntity)

    @Query("DELETE FROM video_bookmarks WHERE videoId = :videoId")
    suspend fun removeBookmark(videoId: String)
}
