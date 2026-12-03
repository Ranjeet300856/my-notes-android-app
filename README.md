# MyNotes - Android Notes App

A modern Android notes application built using **Kotlin** and **Jetpack Compose**, following the MVVM architecture. The app uses Room Database for local data storage and DataStore for storing user preferences.

## About the Project

MyNotes is a personal notes application developed to practice modern Android development concepts and build practical experience with Android architecture and local data persistence.

The project focuses on clean code organization, UI development, local database management, and state handling.

## Features

- Welcome Screen
- Home Screen
- Add Note Screen
- Create and save notes locally
- Store user preferences using DataStore
- Local database management using Room
- MVVM architecture
- Kotlin Coroutines for asynchronous operations
- Navigation between application screens

## Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Programming Language |
| Jetpack Compose | Modern UI Development |
| Room Database | Local Data Storage |
| DataStore | Preferences Storage |
| MVVM | Application Architecture |
| Kotlin Coroutines | Asynchronous Programming |
| Navigation Compose | Screen Navigation |

## Architecture

The application follows the MVVM (Model-View-ViewModel) architecture.

UI Layer
   |
   v
ViewModel
   |
   v
Repository
   |
   v
Room Database

DataStore is used separately to manage application preferences.

## Project Structure

MyNotes/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/com/example/mynotes/
│           │   │
│           │   ├── data/
│           │   │   └── local/
│           │   │       ├── AppPreferences.kt
│           │   │       ├── Note.kt
│           │   │       ├── NoteDao.kt
│           │   │       ├── NoteDataBase.kt
│           │   │       └── NoteRepository.kt
│           │   │
│           │   ├── navigation/
│           │   │   └── navigationGraph.kt
│           │   │
│           │   ├── screens/
│           │   │   ├── AddNoteScreen.kt
│           │   │   ├── Welcome.kt
│           │   │   └── homeScreen.kt
│           │   │
│           │   ├── viewmodel/
│           │   │   ├── MainViewModel.kt
│           │   │   └── NoteViewModel.kt
│           │   │
│           │   ├── ui/theme/
│           │   ├── MainActivity.kt
│           │   └── NotesApp.kt
│           │
│           └── AndroidManifest.xml
│
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md

## Getting Started

### Prerequisites

- Android Studio
- Android SDK
- Git

### Installation

1. Clone the repository:

   git clone https://github.com/Ranjeet300856/my-notes-android-app.git

2. Open the project in Android Studio.

3. Allow Gradle to sync.

4. Run the application on an Android Emulator or physical Android device.

## Learning Objectives

Through this project, I gained practical experience with:

- Modern Android UI development using Jetpack Compose.
- Implementing MVVM architecture.
- Local data persistence using Room Database.
- Managing application preferences using DataStore.
- Handling asynchronous operations with Kotlin Coroutines.
- Managing application navigation.

## Author

**Ranjeet Suthar**

BCA Student | Kotlin Developer | Android Development Learner

- GitHub: [@Ranjeet300856](https://github.com/Ranjeet300856)

## 📱 App Screenshots

### Home Screen
![Home Screen](screenshort/home-screen.png)

### Add Note Screen
![Add Note Screen](screenshort/add-note-screen.png)

### Update Note Screen
![Update Note Screen](screenshort/add-note-screen-update-mode.png)

---

⭐ If you find this project interesting, consider giving it a star!
