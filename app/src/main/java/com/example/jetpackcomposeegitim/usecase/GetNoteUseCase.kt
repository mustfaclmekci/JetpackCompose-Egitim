package com.example.jetpackcompose.usecase

import com.example.jetpackcompose.model.NoteModel
import com.example.jetpackcompose.di.NotesRepository
import javax.inject.Inject

class GetNoteUseCase @Inject constructor(private val notesRepository: NotesRepository) {
    suspend operator fun invoke(id: Int): NoteModel = notesRepository.getNote(id)
}