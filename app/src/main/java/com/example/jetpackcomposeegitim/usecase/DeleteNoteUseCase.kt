package com.example.jetpackcompose.usecase

import com.example.jetpackcompose.di.NotesRepository
import javax.inject.Inject

class DeleteNoteUseCase @Inject constructor(private val notesRepository: NotesRepository) {
    suspend operator fun invoke(id: Int) = notesRepository.deleteNote(id)
}