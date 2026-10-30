package com.example.mynotes
import android.app.Application
import androidx.room.Room
import com.example.mynotes.data.local.NoteDataBase
import com.example.mynotes.data.local.NoteRepository

class NotesApp : Application() {
    val database by lazy {
        Room.databaseBuilder(
            this,
            NoteDataBase::class.java,
            "notes_db"
        ).fallbackToDestructiveMigration(dropAllTables = true).build()
    }

    val repository by lazy {
        NoteRepository(database.dao)
    }
}