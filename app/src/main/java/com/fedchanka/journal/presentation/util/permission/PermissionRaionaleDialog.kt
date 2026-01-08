package com.fedchanka.journal.presentation.util.permission

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.window.DialogProperties

@Composable
fun RecordingPermissionRationaleDialog(onConfirm: () -> Unit, goBack: () -> Unit) {
    AlertDialog(
        onDismissRequest = {},
        title = { Text("Permission Required!") },
        text = { Text("Recording can not function without camera and microphone permissions") },
        icon = { Icon(Icons.Filled.Warning, contentDescription = null) },
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        ),
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text("OK")
            }
        },
        dismissButton = {
            TextButton(onClick = goBack) {
                Text("Back")
            }
        }
    )
}
