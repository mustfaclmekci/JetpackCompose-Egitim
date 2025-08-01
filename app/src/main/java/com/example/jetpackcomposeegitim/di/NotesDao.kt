package com.example.jetpackcompose.di

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.jetpackcompose.model.NoteModel

@Dao
interface NotesDao {

    @Query("SELECT * FROM notes")
    suspend fun getAllNotes() : List<NoteModel>

    @Query("SELECT * FROM notes WHERE id = :id")
    suspend fun getNote(id: Int) : NoteModel

    @Insert
    suspend fun addNote(noteModel: NoteModel)

    @Query("DELETE FROM notes WHERE id = :id")
    suspend fun deleteNote(id: Int)

    @Update
    suspend fun updateNote(noteModel: NoteModel)
}