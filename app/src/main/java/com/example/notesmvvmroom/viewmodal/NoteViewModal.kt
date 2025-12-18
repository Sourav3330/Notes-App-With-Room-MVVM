package com.example.notesmvvmroom.viewmodal

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesmvvmroom.model.Note
import com.example.notesmvvmroom.repository.NoteRepository
import kotlinx.coroutines.launch

class NoteViewModal(app: Application,private  val noteRepository: NoteRepository): AndroidViewModel(app) {
    fun addNote(note: Note) =
        viewModelScope.launch {
            noteRepository.insertNote(note)
        }
 fun deleteNote(note: Note) =
        viewModelScope.launch {
            noteRepository.deleteNote(note)
        }
 fun updateNote(note: Note) =
        viewModelScope.launch {
            noteRepository.updateNote(note)
        }
    fun getAllNotes() = noteRepository.getAllNotes()
    fun searchNote(query: String)=
        noteRepository.searchNote(query)
}