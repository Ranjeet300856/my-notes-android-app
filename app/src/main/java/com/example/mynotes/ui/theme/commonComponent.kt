package com.example.mynotes.ui.theme

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
fun AppIcon(
    imageVector: ImageVector,
    contentDescription: String?
) {
    Icon(
        imageVector = imageVector,
        contentDescription = contentDescription,
        modifier = Modifier.size(26.dp),
        tint = MaterialTheme.colorScheme.onSurface
    )
}

@Composable
fun AppIconButton(
    imageVector: ImageVector,
    contentDescription: String?,
    onclick: () -> Unit
) {
    IconButton(
        onClick = onclick
    ) {
        AppIcon(imageVector, contentDescription)
    }
}

@Composable
fun appTextFieldColors() = TextFieldDefaults.colors(
    focusedContainerColor = MaterialTheme.colorScheme.background,
    focusedTextColor = MaterialTheme.colorScheme.onBackground,
    unfocusedContainerColor = MaterialTheme.colorScheme.background,
    unfocusedTextColor = MaterialTheme.colorScheme.onBackground,
    focusedIndicatorColor = Color.Transparent,
    unfocusedIndicatorColor = Color.Transparent
)