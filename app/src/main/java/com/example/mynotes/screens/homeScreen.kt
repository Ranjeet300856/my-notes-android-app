package com.example.mynotes.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mynotes.data.local.Note
import com.example.mynotes.ui.theme.AppGradient
import com.example.mynotes.ui.theme.AppIcon
import com.example.mynotes.ui.theme.AppIconButton
import com.example.mynotes.ui.theme.darkNoteCardColors
import com.example.mynotes.ui.theme.lightNoteCardColors
import com.example.mynotes.viewmodel.NoteViewModel

@Composable
fun HomeScreen(
    viewModel: NoteViewModel,
    onAddClick: () -> Unit,
    onNoteClick: (Int) -> Unit
) {
    //Local Variable
    val snackBarHostState = remember { SnackbarHostState() }

    //LaunchedEffect
    LaunchedEffect(key1 = true) {
        viewModel.eventFlow.collect { message ->
            viewModel.clearEvent()
            val result = snackBarHostState.showSnackbar(
                message = message,
                actionLabel = "UNDO",
                duration = SnackbarDuration.Short
            )

            if(result == SnackbarResult.ActionPerformed) {
                viewModel.undoDelete()
            }
        }
    }

    //Scaffold
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { TopBar() },
        snackbarHost = { SnackbarHost(hostState = snackBarHostState) },
        floatingActionButton = { MyFloatingActionButton(onAddClick) }
    ) {
        innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth()
                    .heightIn(min = 56.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                tonalElevation = 2.dp,
                shape = RoundedCornerShape(28.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AppIcon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search Note"
                    )

                    TextField(
                        value = viewModel.searchQuery,
                        onValueChange = {
                            viewModel.onQueryChange(it)
                        },
                        singleLine = true,

                        modifier = Modifier.weight(1f),
                        placeholder = {
                            Text("Search Notes...")
                        },

                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            disabledContainerColor = Color.Transparent,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        )
                    )

                    if(viewModel.searchQuery.isNotEmpty()) {
                        AppIconButton(
                            imageVector = Icons.Default.Clear,
                            contentDescription = "Clear All"
                        ) {
                            viewModel.onQueryChange("")
                        }
                    }
                }
            }

            if(viewModel.allNotes.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    if (viewModel.searchQuery.isNotEmpty()) {
                        Text(
                            text = "No notes matching \"${viewModel.searchQuery}\""
                        )
                    } else {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "No notes yet",
                                style = MaterialTheme.typography.titleMedium
                            )

                            TextButton(
                                onClick = {
                                    onAddClick()
                                }
                            ) {
                                Text(
                                    text = "Create your first note",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        itemsIndexed(viewModel.allNotes, key = { _, note -> note.noteId }) { index, note ->
                            NoteCard(
                                noteItem = note,
                                onNoteClick = onNoteClick,
                                viewModel = viewModel,
                                index = index
                            )
                        }
                    }
                }
            }
        }
    }


//Top App Bar
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar() {
    TopAppBar(
        title = {
            Text(
                text = buildAnnotatedString {
                    withStyle(
                        style = SpanStyle(
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    ) {
                        append("My")
                    }
                    withStyle(
                        style = SpanStyle(
                            brush = AppGradient
                        )
                    ) {
                        append("Notes")
                    }
                },
                fontSize = 25.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.sp
            )
        }
    )
}

//Floating Action Button
@Composable
fun MyFloatingActionButton(onAddClick: () -> Unit) {
    FloatingActionButton(
        onClick = {
            onAddClick()
        },
        shape = CircleShape
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(
                    brush = AppGradient,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            AppIcon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add Note"
            )
        }
    }
}

//NoteCard
@Composable
fun NoteCard(
    noteItem: Note,
    viewModel: NoteViewModel,
    onNoteClick: (Int) -> Unit,
    index: Int,
) {
    val colors = if (isSystemInDarkTheme()) {
        darkNoteCardColors
    } else {
        lightNoteCardColors
    }

    val cardColor = colors[index % colors.size]
    Card(
        modifier = Modifier.fillMaxWidth()
            .padding(10.dp)
            .height(85.dp)
            .border(
                width = 2.dp,
                color = cardColor.content.copy(alpha = 0.2f),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable {
                onNoteClick(noteItem.noteId)
            },

        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize()
                .background(
                    brush = cardColor.background,
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(start = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        brush = cardColor.background
                    ),
                contentAlignment = Alignment.Center
            ) {
                AppIcon(
                    imageVector = Icons.Filled.Description,
                    contentDescription = "Note Icon"
                )
            }

            Spacer(modifier = Modifier.width(15.dp))

            Column(
                modifier = Modifier.weight(1f),
            ) {
                if(noteItem.title.isNotBlank()) {
                    Text(
                        text = noteItem.title,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 22.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        color = cardColor.content
                    )

                    Spacer(modifier = Modifier.height(4.dp))
                }

                Text(
                    text = noteItem.note,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    lineHeight = 18.sp,
                    maxLines = if(noteItem.title.isNotBlank()) 2 else 3,
                    overflow = TextOverflow.Ellipsis,
                    color = cardColor.content
                )
            }


            AppIconButton(
                imageVector = Icons.Default.Delete,
                contentDescription = "Delete Note"
            ) {
                viewModel.deleteNote(noteItem)
            }
        }
    }
}