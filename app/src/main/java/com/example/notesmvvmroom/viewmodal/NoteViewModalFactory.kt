package com.example.notesmvvmroom.viewmodal

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.notesmvvmroom.repository.NoteRepository

class NoteViewModalFactory(val app: Application,private val noteRepository: NoteRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return NoteViewModal(app,noteRepository) as T
     }
}

//Analogy (to make it simple) why we requir
//
//Imagine Android is a factory worker who can only build simple chairs (no parameters).
//You want a custom chair with cushions and color (ViewModel with repository, context).
//
//So you give Android a manual (NoteViewModelFactory)
//that explains how to build your custom ViewModel.
//
//Then Android can follow your manual and create your NoteViewModel correctly.