package com.example.jetpackcompose.usecase

import androidx.compose.runtime.MutableState
import com.example.jetpackcompose.model.NoteModel
import com.example.jetpackcompose.di.NotesRepository
import javax.inject.Inject

class GetNotesUseCase @Inject constructor(private val notesRepository: NotesRepository) {
    suspend operator fun invoke(): List<NoteModel> = notesRepository.getAllNotes()
}