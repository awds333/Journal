package com.fedchanka.journal.presentation.recording

import android.net.Uri
import androidx.camera.video.Recording

sealed interface RecordingEvent

data class RecordingStarted(val recording: Recording) : RecordingEvent
data class RecordingStopped(val uri: Uri, val unexpectedly: Boolean) : RecordingEvent
data class ChangeRecordingName(val name: String) : RecordingEvent
data object DiscardRecording : RecordingEvent
data object SaveRecording : RecordingEvent