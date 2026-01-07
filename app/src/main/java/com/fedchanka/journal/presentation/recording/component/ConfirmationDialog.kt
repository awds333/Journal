package com.fedchanka.journal.presentation.recording.component

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun ConfirmationDialog(
    onDismissRequest: () -> Unit,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit = {},
    messageText: String,
    confirmLabel: String,
    dismissLabel: String
) {
    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = { Text(text = "Confirm Action") },
        text = { Text(messageText) },
        confirmButton = {
            TextButton(onClick = {
                onConfirm()
                onDismissRequest()
            }) {
                Text(confirmLabel)
            }
        },
        dismissButton = {
            TextButton(onClick = {
                onDismiss()
                onDismissRequest()
            }) {
                Text(dismissLabel)
            }
        }
    )
}
