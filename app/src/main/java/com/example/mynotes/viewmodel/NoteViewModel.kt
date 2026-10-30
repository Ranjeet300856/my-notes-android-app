package com.example.mynotes.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mynotes.data.local.Note
import com.example.mynotes.data.local.NoteRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class NoteViewModel(private val repository: NoteRepository) : ViewModel() {
    //--------------- Data Members ---------------//
    var title by mutableStateOf("")
    var noteText by mutableStateOf("")
    var allNotes by mutableStateOf<List<Note>>(emptyList())
    private var originalTitle = ""
    private var originalNoteText = ""
    private var recentlyDeletedNote: Note? = null
    private val _eventFlow = MutableSharedFlow<String>(replay = 1)
    val eventFlow = _eventFlow.asSharedFlow()
    var searchQuery by mutableStateOf("")
    private var searchJob: Job? = null



    //--------------- Member Functions ---------------//
    init {
        getAllNotes()
    }

    private var currentLoadedNoteId: Int? = null

    fun initNote(noteId: Int) {
        if (currentLoadedNoteId == noteId) return
        currentLoadedNoteId = noteId
        if (noteId != -1) {
            getNoteById(noteId)
        } else {
            clearNote()
        }
    }

    fun resetCurrentNoteId() {
        currentLoadedNoteId = null
    }

    fun saveNote(id: Int) {
        viewModelScope.launch {
            if(id == -1 ) {
                val newNote = Note(note = noteText, title = title)
                repository.insertNote(newNote)
                noteText = ""
                title = ""
            } else {
                val updateExistingNote = Note(noteId = id, title = title, note = noteText)
                repository.updateNote(updateExistingNote)
            }
        }
    }

    private fun getAllNotes() {
        viewModelScope.launch {
            repository.getAllNotes().collect { list ->
                allNotes = list
            }
        }
    }

    fun getNoteById(id: Int) {
        viewModelScope.launch {
            val existingNote = repository.getNoteById(id)
            existingNote?.let { note ->
                title = note.title
                noteText = note.note
                originalTitle = note.title
                originalNoteText = note.note
            }
        }
    }

    fun hasNoteChanged(): Boolean {
        return title.trim() != originalTitle.trim() || noteText.trim() != originalNoteText.trim()
    }

    fun clearNote() {
        title = ""
        noteText = ""
        originalNoteText = ""
        originalTitle = ""
    }

    fun deleteNote(noteItem: Note) {
        viewModelScope.launch {
            recentlyDeletedNote = noteItem
            repository.deleteNote(noteItem)
            _eventFlow.emit("Note deleted")
        }
    }

    fun undoDelete() {
        viewModelScope.launch {
            recentlyDeletedNote?.let { note ->
                repository.insertNote(note)
                recentlyDeletedNote = null
            }
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    fun clearEvent() {
        _eventFlow.resetReplayCache()
    }

    fun onQueryChange(newQuery: String) {
        searchQuery = newQuery
        searchJob?.cancel()

        searchJob = viewModelScope.launch {
            if (newQuery.trim().isEmpty()) {
                repository.getAllNotes().collect { list ->
                    allNotes = list
                }
            } else {
                repository.searchNotes(newQuery).collect { filteredList ->
                    allNotes = filteredList
                }
            }
        }
    }
}