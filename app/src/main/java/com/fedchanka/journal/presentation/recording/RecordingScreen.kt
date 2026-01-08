package com.fedchanka.journal.presentation.recording

import androidx.activity.compose.BackHandler
import androidx.camera.core.CameraSelector
import androidx.camera.video.VideoRecordEvent.Finalize
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.video.AudioConfig
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fedchanka.journal.presentation.recording.component.CameraChangeButton
import com.fedchanka.journal.presentation.recording.component.CameraPreview
import com.fedchanka.journal.presentation.recording.component.ConfirmationDialog
import com.fedchanka.journal.presentation.recording.component.RecordSavingDialog
import com.fedchanka.journal.presentation.recording.component.RecordButton
import com.fedchanka.journal.presentation.util.LifecycleStartEffect
import com.fedchanka.journal.presentation.util.LocalPermissionController
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@Composable
fun RecordingScreen(
    cameraController: LifecycleCameraController,
    onComplete: () -> Unit,
    viewModel: RecordingViewModel = koinViewModel()
) {
    Box {
        val state by viewModel.state.collectAsStateWithLifecycle()

        val context = LocalContext.current
        val permissionController = LocalPermissionController.current
        val scope = rememberCoroutineScope()
        var stopDialogVisible by remember { mutableStateOf(false) }

        LifecycleStartEffect {
            permissionController.requestPermissionsIfNeeded()
        }

        BackHandler(enabled = state is RecordingState.InProgress) {
            stopDialogVisible = true
        }

        if (stopDialogVisible) {
            ConfirmationDialog(
                onDismissRequest = { stopDialogVisible = false },
                onConfirm = { (state as? RecordingState.InProgress)?.recording?.stop() },
                messageText = "Are you sure you want to stop recording?",
                confirmLabel = "Stop",
                dismissLabel = "Cancel"
            )
        }

        LaunchedEffect(state) {
            when (state) {
                is RecordingState.Completed -> onComplete()
                !is RecordingState.InProgress -> stopDialogVisible = false
                else -> Unit
            }
        }

        CameraPreview(cameraController, modifier = Modifier.fillMaxSize())

        (state as? RecordingState.Confirmation)?.let { currentState ->
            RecordSavingDialog(
                name = currentState.name,
                onNameChange = { viewModel.handleEvent(ChangeRecordingName(it)) },
                onConfirm = { viewModel.handleEvent(SaveRecording) },
                onDiscard = { viewModel.handleEvent(DiscardRecording) }
            )
        }

        RecordButton(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 50.dp),
            isRecording = { state is RecordingState.InProgress },
            onClick = {
                if (permissionController.hasPermissions()) {
                    when (val currentState = state) {
                        is RecordingState.Ready -> {
                            val recording = cameraController.startRecording(
                                currentState.outputOptions,
                                AudioConfig.create(true),
                                ContextCompat.getMainExecutor(context)
                            ) { event ->
                                if (event is Finalize) {

                                    viewModel.handleEvent(
                                        RecordingStopped(
                                            uri = event.outputResults.outputUri,
                                            unexpectedly = event.error != Finalize.ERROR_NONE
                                        )
                                    )
                                }
                            }
                            viewModel.handleEvent(RecordingStarted(recording))
                        }

                        is RecordingState.InProgress -> {
                            currentState.recording.stop()
                        }

                        else -> Unit
                    }
                } else {
                    scope.launch { permissionController.requestPermissionsIfNeeded() }
                }
            }
        )

        if (state !is RecordingState.InProgress) {
            CameraChangeButton(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(all = 50.dp),
                onClick = {
                    cameraController.cameraSelector =
                        if (cameraController.cameraSelector == CameraSelector.DEFAULT_BACK_CAMERA) {
                            CameraSelector.DEFAULT_FRONT_CAMERA
                        } else CameraSelector.DEFAULT_BACK_CAMERA
                }
            )
        }
    }
}
