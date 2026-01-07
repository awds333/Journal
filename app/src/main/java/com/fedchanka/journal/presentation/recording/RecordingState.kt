package com.fedchanka.journal.presentation.recording

import android.net.Uri
import androidx.camera.video.FileOutputOptions
import androidx.camera.video.Recording

sealed interface RecordingState {
    object Loading : RecordingState
    data class Ready(val outputOptions: FileOutputOptions) : RecordingState
    data class InProgress(val recording: Recording) : RecordingState
    data class Confirmation(val uri: Uri, val unexpectedlyEnded: Boolean, val name: String = "") : RecordingState
    data object Completed : RecordingState
}