package com.example.jetpackcompose.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes") //room veritabanı için entity
data class NoteModel (
    @PrimaryKey(autoGenerate = true) //benzersiz bir id üretmesini sağlar
    val id: Int = 0,
    val noteTitle: String,
    val noteDetail: String
)