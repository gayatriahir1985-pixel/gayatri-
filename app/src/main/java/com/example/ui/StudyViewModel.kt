package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.StudyRepository
import com.example.data.local.FlashcardProgressEntity
import com.example.data.local.LastReadEntity
import com.example.data.local.QuizScoreEntity
import com.example.data.local.StudentProfileEntity
import com.example.data.local.StudyDatabase
import com.example.data.local.VideoBookmarkEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StudyViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = StudyRepository(StudyDatabase.getInstance(application).studyDao())

    val profile: StateFlow<StudentProfileEntity?> = repository.profile.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), null
    )
    val lastRead: StateFlow<LastReadEntity?> = repository.lastRead.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), null
    )
    val quizScores: StateFlow<List<QuizScoreEntity>> = repository.quizScores.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )
    val bookmarks: StateFlow<List<VideoBookmarkEntity>> = repository.bookmarks.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList()
    )

    private val _selectedClass = MutableStateFlow(9)
    val selectedClass: StateFlow<Int> = _selectedClass.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    fun selectClass(classNumber: Int) {
        _selectedClass.value = classNumber
    }

    fun observeFlashcardProgress(chapterId: String): Flow<List<FlashcardProgressEntity>> =
        repository.observeFlashcardProgress(chapterId)

    fun saveLastRead(classNumber: Int, bookId: String, chapterId: String, modeLabelHi: String) {
        viewModelScope.launch {
            repository.saveLastRead(classNumber, bookId, chapterId, modeLabelHi)
        }
    }

    fun markFlashcard(cardId: String, chapterId: String, status: String) {
        viewModelScope.launch {
            repository.markFlashcard(cardId, chapterId, status)
        }
    }

    fun resetFlashcards(chapterId: String) {
        viewModelScope.launch {
            repository.resetChapterFlashcards(chapterId)
        }
    }

    fun saveQuizScore(
        chapterId: String,
        chapterTitleHi: String,
        subjectHi: String,
        score: Int,
        total: Int
    ) {
        viewModelScope.launch {
            repository.recordQuizScore(chapterId, chapterTitleHi, subjectHi, score, total)
        }
    }

    fun saveProfile(updated: StudentProfileEntity) {
        viewModelScope.launch {
            repository.saveProfile(updated)
            _selectedClass.value = updated.classNumber
        }
    }

    fun toggleBookmark(videoId: String, currentlySaved: Boolean) {
        viewModelScope.launch {
            repository.toggleBookmark(videoId, currentlySaved)
        }
    }
}
