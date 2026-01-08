package com.fedchanka.journal.presentation.recording

import android.net.Uri
import androidx.camera.video.Recording
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fedchanka.journal.domain.FileRepository
import com.fedchanka.journal.domain.RecordRepository
import com.fedchanka.journal.domain.usecase.SaveRecordUseCase
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RecordingViewModel(
    private val fileRepository: FileRepository,
    private val saveRecordUseCase: SaveRecordUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<RecordingState>(RecordingState.Loading)
    val state: StateFlow<RecordingState> = _state.onStart {
        _state.value = RecordingState.Ready(fileRepository.fileOutputOptions())
    }.stateIn(viewModelScope, SharingStarted.Companion.Lazily, RecordingState.Loading)

    fun handleEvent(event: RecordingEvent) {
        when (event) {
            is RecordingStarted -> startedRecording(event.recording)
            is RecordingStopped -> recordFinalized(event.uri, event.unexpectedly)
            is ChangeRecordingName -> changeRecordingName(event.name)
            is DiscardRecording -> discardRecording()
            is SaveRecording -> saveRecording()
        }
    }

    private fun startedRecording(recording: Recording) {
        _state.value = RecordingState.InProgress(recording)
    }

    private fun recordFinalized(recordUri: Uri, unexpectedly: Boolean) {
        _state.value = RecordingState.Confirmation(recordUri, unexpectedly)
    }

    private fun changeRecordingName(name: String) = _state.update { currentState ->
        if (currentState is RecordingState.Confirmation) {
            currentState.copy(name = name)
        } else {
            currentState
        }
    }

    private fun discardRecording() {
        val currentState = _state.value as? RecordingState.Confirmation ?: return

        _state.value = RecordingState.Ready(fileRepository.fileOutputOptions())

        viewModelScope.launch(NonCancellable) {
            fileRepository.deleteFile(currentState.uri)
        }
    }

    private fun saveRecording() {
        val currentState = _state.value as? RecordingState.Confirmation ?: return

        _state.value = RecordingState.Completed

        viewModelScope.launch(NonCancellable) {
            saveRecordUseCase(currentState.uri, currentState.name)
        }
    }
}
