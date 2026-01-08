package com.fedchanka.journal.presentation.recording.component

import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


@Composable
fun RecordingNameInput(
    name: String,
    onNameChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        modifier = modifier,
        value = name,
        onValueChange = onNameChange,
        label = { Text("Record description (optional)") },
    )
}
