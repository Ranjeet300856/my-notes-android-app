package com.example.mynotes.data.local
import kotlinx.coroutines.flow.Flow

class NoteRepository(private val dao: NoteDao) {
    suspend fun insertNote(note: Note) {
        dao.insertNote(note)
    }

    fun getAllNotes(): Flow<List<Note>> {
        return dao.getAllNotes()
    }

    suspend fun getNoteById(id: Int): Note? {
        return dao.getNoteById(id)
    }

    suspend fun updateNote(note: Note) {
        dao.updateNote(note)
    }

    suspend fun deleteNote(note: Note) {
        dao.deleteNote(note)
    }

    fun searchNotes(query: String): Flow<List<Note>> {
        return dao.searchNotes(query)
    }
}