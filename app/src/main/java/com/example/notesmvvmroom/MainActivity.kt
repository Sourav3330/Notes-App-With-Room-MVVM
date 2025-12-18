package com.example.notesmvvmroom

import android.os.Bundle

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

import androidx.core.splashscreen.SplashScreen
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.notesmvvmroom.database.NoteDatabase
import com.example.notesmvvmroom.repository.NoteRepository
import com.example.notesmvvmroom.viewmodal.NoteViewModal
import com.example.notesmvvmroom.viewmodal.NoteViewModalFactory

import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

class MainActivity : AppCompatActivity() {

    lateinit var  noteViewModal: NoteViewModal
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        splashScreen.setKeepOnScreenCondition {
            false // true if you want to delay
        }
        setupViewModal()
    }

    private fun setupViewModal(){

        val noteRepository = NoteRepository(NoteDatabase(this))
        val viewModalProviderFactory  = NoteViewModalFactory(application, noteRepository )
        noteViewModal= ViewModelProvider(this,viewModalProviderFactory)[NoteViewModal::class.java]
    }
}