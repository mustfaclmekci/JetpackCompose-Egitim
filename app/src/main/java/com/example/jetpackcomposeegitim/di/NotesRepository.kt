package com.example.jetpackcompose.di

import com.example.jetpackcompose.model.NoteModel
import javax.inject.Inject

class NotesRepository @Inject constructor(private val notesDao: NotesDao) {

    suspend fun getAllNotes() : List<NoteModel> = notesDao.getAllNotes()

    suspend fun getNote(id: Int) : NoteModel = notesDao.getNote(id)

    suspend fun addNotes(noteModel: NoteModel) {
        notesDao.addNote(noteModel)
    }

    suspend fun deleteNote(id: Int) {
        notesDao.deleteNote(id)
    }

    suspend fun updateNotes(noteModel: NoteModel) {
        notesDao.updateNote(noteModel)
    }
}