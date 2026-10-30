package com.example.mynotes.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.mynotes.screens.*
import com.example.mynotes.viewmodel.MainViewModel
import com.example.mynotes.viewmodel.NoteViewModel

@Composable
fun NavigationGraph(
    viewModel: NoteViewModel,
    mainViewModel: MainViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    //Local Variables
    val isOnboardingCompleted by mainViewModel.isOnboardingCompleted.collectAsState()
    if (isOnboardingCompleted == null) {
        return
    }
    val startDestination = if (isOnboardingCompleted == true) "home" else "welcome"

    //Navigation Host
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(route = "welcome") { WelcomeScreen(
                mainViewModel,
                onboardingCompleted = {
                navController.navigate("home") {
                    popUpTo("welcome") { inclusive = true }
                    }
                },
                )
        }
        composable(route = "home") {
            HomeScreen(
                onAddClick = { navController.navigate("addNote") },
                onNoteClick = { noteId -> navController.navigate("addNote?noteId=${noteId}") },
                viewModel = viewModel
            )
        }

        composable(
            route = "addNote?noteId={noteId}",
            arguments = listOf(
                navArgument(name = "noteId") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getInt("noteId") ?: -1
            AddNoteScreen(
                back = { navController.popBackStack() },
                viewModel = viewModel,
                noteId = noteId
            )
        }
    }
}