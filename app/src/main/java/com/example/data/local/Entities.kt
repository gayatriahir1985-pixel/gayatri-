package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "student_profile")
data class StudentProfileEntity(
    @PrimaryKey val id: Int = 1,
    val studentName: String = "आयुष अहिरवार",
    val schoolName: String = "सरदार पटेल सीएम राइज़ स्कूल",
    val classNumber: Int = 9,
    val targetExams: String = "JEE, NEET",
    val bio: String = "",
    val customSections: String = "" // newline-separated custom sections
)

@Entity(tableName = "last_read")
data class LastReadEntity(
    @PrimaryKey val id: Int = 1,
    val classNumber: Int = 9,
    val bookId: String = "c9_science",
    val chapterId: String = "c9_sci_1",
    val lastModeLabelHi: String = "पॉडकास्ट जारी रखें",
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "flashcard_progress")
data class FlashcardProgressEntity(
    @PrimaryKey val cardId: String,
    val chapterId: String,
    val status: String // "mastered" | "review"
)

@Entity(tableName = "quiz_scores")
data class QuizScoreEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val chapterId: String,
    val chapterTitleHi: String,
    val subjectHi: String,
    val score: Int,
    val total: Int,
    val completedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "video_bookmarks")
data class VideoBookmarkEntity(
    @PrimaryKey val videoId: String,
    val savedAt: Long = System.currentTimeMillis()
)
