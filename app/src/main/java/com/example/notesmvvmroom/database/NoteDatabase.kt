package com.example.notesmvvmroom.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.notesmvvmroom.model.Note
import kotlin.concurrent.Volatile

@Database (entities = [Note::class], version = 1)  //[list of all tables class if we use multiple table then we use this brackets],version = It tells Room: “Hey, the schema changed!”
//Then Room can migrate the old database (v1) to the new one (v2)
abstract class NoteDatabase:RoomDatabase() {
    abstract fun getNoteDao(): NoteDao
    companion object{
        @Volatile
        private var instance: NoteDatabase? = null
        private val LOCK = Any()

        operator fun invoke(context: Context) = instance ?:synchronized(LOCK) { //? = null check shortcut ,
            instance ?:
            createDatabase(context).also {//createDatabase(context) does NOT create a new file on storage unless the file doesn’t exist. it means after restart it reopen same file not create same again
                instance = it
            }
        }
        private fun createDatabase(context: Context) =
            Room.databaseBuilder(
                context.applicationContext,
                NoteDatabase::class.java,
                "note_db"
            ).build()
        }

    }
//🔍 Flow of access:
//
//App starts → companion object is loaded automatically.
//
//You call NoteDatabase.getDatabase(context) → companion object checks instance.
//
//If instance is null → creates the real database object.
//
//Returns the same instance every time you call it.
//
//You use this object to access DAOs and perform database operations.



