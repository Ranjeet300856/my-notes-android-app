package com.example.mynotes.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.mynotes.data.local.Note
import com.example.mynotes.ui.theme.AppGradient
import com.example.mynotes.ui.theme.AppIconButton
import com.example.mynotes.ui.theme.appTextFieldColors
import com.example.mynotes.viewmodel.NoteViewModel

//Add NoteScreen
@Composable
fun AddNoteScreen(
    viewModel: NoteViewModel,
    noteId: Int,
    back: () -> Boolean
) {
    LaunchedEffect(key1 = noteId) {
        viewModel.initNote(noteId)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { TopBarAddNote(back, viewModel, noteId = noteId) }
    ) {
        innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
                .fillMaxSize()
        ) {
            TextField(
                value = viewModel.title,
                onValueChange = {
                    viewModel.title = it
                },

                placeholder = {
                  Text(
                      text = "Title",
                      fontSize = 28.sp,
                      fontWeight = FontWeight.Bold,
                      style = TextStyle(
                          brush = AppGradient
                      )
                  )
                },

                textStyle = TextStyle(
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    brush = AppGradient
                ),
                singleLine = true,

                modifier = Modifier.fillMaxWidth(),
                colors = appTextFieldColors()
            )

            TextField(
                value = viewModel.noteText,
                onValueChange = {
                    viewModel.noteText = it
                },
                placeholder = {
                    Text("Write Your Notes Here...")
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),

                colors = appTextFieldColors()
            )
        }
    }
}

//Top Appbar for Add Note Screen
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarAddNote(back: () -> Boolean, viewModel: NoteViewModel, noteId: Int) {
    CenterAlignedTopAppBar(
        title = {},

        navigationIcon = {
            AppIconButton(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back"
            ) {
                viewModel.resetCurrentNoteId()
                back()
            }
        },

        actions = {
            val hasContent = viewModel.noteText.trim().isNotEmpty() || viewModel.title.trim().isNotEmpty()
            val isButtonEnabled = if (noteId == -1) {
                hasContent
            } else {
                hasContent && viewModel.hasNoteChanged()
            }

            if(noteId != -1) {
                AppIconButton(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete Note"
                ) {
                    val noteToDelete = Note(
                        noteId = noteId,
                        title = viewModel.title,
                        note = viewModel.noteText
                    )

                    viewModel.deleteNote(noteToDelete)
                    viewModel.resetCurrentNoteId()
                    back()
                }
            }

            TextButton(
                onClick = {
                    viewModel.saveNote(noteId)
                    viewModel.resetCurrentNoteId()
                    back()
                },

                enabled = isButtonEnabled
            ) {
                if(isButtonEnabled) {
                    Text(
                        if (noteId == -1) "Save" else "Update",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        style = TextStyle(
                            brush = AppGradient
                        )
                    )
                } else {
                    Text(
                        if (noteId == -1) "Save" else "Update",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
        }
    )
}