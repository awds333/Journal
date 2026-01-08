package com.fedchanka.journal.presentation.recording.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

@Composable
fun RecordSavingDialog(
    name: String,
    onNameChange: (String) -> Unit,
    onConfirm: () -> Unit,
    onDiscard: () -> Unit
) {
    AlertDialog(
        onDismissRequest = {},
        properties = DialogProperties(
            usePlatformDefaultWidth = true,
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        ),
        confirmButton = {
            TextButton(onConfirm) {
                Text("Confirm")
            }
        },
        dismissButton = {
            TextButton(onDiscard) {
                Text("Discard")
            }
        },
        title = { Text("Record saving") },
        text = {
            RecordingNameInput(name, onNameChange, modifier = Modifier.fillMaxWidth())
        }
    )
}

