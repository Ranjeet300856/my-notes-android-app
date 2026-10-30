package com.example.mynotes.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)


//Gradient Colors
val AppGradient = Brush.horizontalGradient(
    colors = listOf(
        Color(0xFFB026FF),
        Color(0xFF6C3BFF)
    )
)

data class NoteCardColor(
    val background: Brush,
    val content: Color
)

val lightNoteCardColors = listOf(
    // 1. Purple Gradient
    NoteCardColor(
        background = Brush.horizontalGradient(
            colors = listOf(Color(0xFFF3E5FF), Color(0xFFDCC2FF))
        ),
        content = Color(0xFF3B176D)
    ),

    // 2. Green Gradient
    NoteCardColor(
        background = Brush.horizontalGradient(
            colors = listOf(Color(0xFFE0F8EB), Color(0xFFB8E8CE))
        ),
        content = Color(0xFF14532D)
    ),

    // 3. Pink Gradient
    NoteCardColor(
        background = Brush.horizontalGradient(
            colors = listOf(Color(0xFFFFE5EF), Color(0xFFFFC4D9))
        ),
        content = Color(0xFF831843)
    ),

    // 4. Golden Gradient
    NoteCardColor(
        background = Brush.horizontalGradient(
            colors = listOf(Color(0xFFFFF5D6), Color(0xFFFFE5A3))
        ),
        content = Color(0xFF713F12)
    ),

    // 5. Blue Gradient
    NoteCardColor(
        background = Brush.horizontalGradient(
            colors = listOf(Color(0xFFE3EDFF), Color(0xFFBFD5FF))
        ),
        content = Color(0xFF1E3A8A)
    ),

    // 6. Orange Gradient
    NoteCardColor(
        background = Brush.horizontalGradient(
            colors = listOf(Color(0xFFFFEBDD), Color(0xFFFFD0AD))
        ),
        content = Color(0xFF7C2D12)
    ),

    // 7. Teal Gradient
    NoteCardColor(
        background = Brush.horizontalGradient(
            colors = listOf(Color(0xFFDDF8F6), Color(0xFFB0E7E3))
        ),
        content = Color(0xFF134E4A)
    )
)

val darkNoteCardColors = listOf(
    // 1. Purple Gradient
    NoteCardColor(
        background = Brush.horizontalGradient(
            colors = listOf(Color(0xFF402565), Color(0xFF291641))
        ),
        content = Color(0xFFF0E5FF)
    ),

    // 2. Green Gradient
    NoteCardColor(
        background = Brush.horizontalGradient(
            colors = listOf(Color(0xFF194A3D), Color(0xFF10352C))
        ),
        content = Color(0xFFD1FAE5)
    ),

    // 3. Pink Gradient
    NoteCardColor(
        background = Brush.horizontalGradient(
            colors = listOf(Color(0xFF59283F), Color(0xFF3D1B2C))
        ),
        content = Color(0xFFFFE4ED)
    ),

    // 4. Golden Gradient
    NoteCardColor(
        background = Brush.horizontalGradient(
            colors = listOf(Color(0xFF554322), Color(0xFF3A2D17))
        ),
        content = Color(0xFFFFF0CC)
    ),

    // 5. Blue Gradient
    NoteCardColor(
        background = Brush.horizontalGradient(
            colors = listOf(Color(0xFF203D6C), Color(0xFF152847))
        ),
        content = Color(0xFFE0ECFF)
    ),

    // 6. Orange Gradient
    NoteCardColor(
        background = Brush.horizontalGradient(
            colors = listOf(Color(0xFF60351F), Color(0xFF422416))
        ),
        content = Color(0xFFFFE8D6)
    ),

    // 7. Teal Gradient
    NoteCardColor(
        background = Brush.horizontalGradient(
            colors = listOf(Color(0xFF1D4D52), Color(0xFF13363A))
        ),
        content = Color(0xFFD9F5F5)
    )
)