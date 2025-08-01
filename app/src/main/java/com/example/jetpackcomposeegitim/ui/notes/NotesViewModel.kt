package com.example.jetpackcompose.ui.notes

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jetpackcompose.model.NoteModel
import com.example.jetpackcompose.usecase.AddNotesUseCase
import com.example.jetpackcompose.usecase.DeleteNoteUseCase
import com.example.jetpackcompose.usecase.GetNoteUseCase
import com.example.jetpackcompose.usecase.GetNotesUseCase
import com.example.jetpackcompose.usecase.UpdateNoteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(
    private val getNotesUseCase: GetNotesUseCase,
    private val GetNoteUseCase: GetNoteUseCase,

    private val addNotesUseCase: AddNotesUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase,
    private val updateNoteUseCase: UpdateNoteUseCase
): ViewModel() {
    private val _notes = mutableStateOf<List<NoteModel>>(emptyList())
    val notes: State<List<NoteModel>> = _notes
    private var _notesDetail = mutableStateOf<NoteModel?>(value = null)
    val notesDetail: State<NoteModel?> = _notesDetail


    init {
        getAllNotes()
    }

    private fun getAllNotes() {
        viewModelScope.launch {
            _notes.value = getNotesUseCase()
        }
    }
    fun getNote(id: Int) {
        viewModelScope.launch {
            _notesDetail.value = GetNoteUseCase.invoke(id)
        }
    }

    fun addNote(text: String, detail: String) {
        viewModelScope.launch {
            addNotesUseCase(note = NoteModel(noteTitle = text, noteDetail = detail))
            getAllNotes()
        }
    }

    fun deleteNote(id: Int) {
        viewModelScope.launch {
            deleteNoteUseCase(id)
            getAllNotes()
        }
    }

    fun updateNote(noteModel: NoteModel) {
        viewModelScope.launch {
            updateNoteUseCase(noteModel)
            getAllNotes()
        }
    }
}