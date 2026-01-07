package com.fedchanka.journal.presentation.recording.component

import androidx.compose.foundation.BorderStroke
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Cameraswitch
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CameraChangeButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedIconButton(
        modifier = modifier,
        onClick = onClick,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onPrimary)
    ) {
        Icon(
            imageVector = Icons.Rounded.Cameraswitch,
            tint = MaterialTheme.colorScheme.onPrimary,
            contentDescription = "Change Camera"
        )
    }
}
