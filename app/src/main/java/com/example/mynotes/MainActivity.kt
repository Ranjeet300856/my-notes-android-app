package com.example.mynotes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.mynotes.navigation.NavigationGraph
import com.example.mynotes.ui.theme.MyNotesTheme
import com.example.mynotes.viewmodel.NoteViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       enableEdgeToEdge()

        val viewModel: NoteViewModel by viewModels {
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    val app = application as NotesApp
                    @Suppress("UNCHECKED_CAST")
                    return NoteViewModel(app.repository) as T
                }
            }
        }

        setContent {
            MyNotesTheme {
                NavigationGraph(viewModel)
            }
        }
    }
}