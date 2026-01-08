package com.fedchanka.journal.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.camera.view.CameraController
import androidx.camera.view.LifecycleCameraController
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.fedchanka.journal.presentation.catalog.CatalogScreen
import com.fedchanka.journal.presentation.recording.RecordingScreen
import com.fedchanka.journal.presentation.util.permission.ActivityPermissionController
import com.fedchanka.journal.presentation.util.permission.LocalPermissionController
import com.fedchanka.journal.presentation.util.permission.RecordingPermissionRationaleDialog
import com.fedchanka.journal.ui.theme.JournalTheme

class MainActivity : ComponentActivity() {

    private val permissionsController = ActivityPermissionController(this)

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            JournalTheme {
                CompositionLocalProvider(
                    LocalPermissionController provides permissionsController
                ) {
                    val navController = rememberNavController()

                    NavHost(navController, startDestination = NavigationDestinations.Catalogue) {
                        composable<NavigationDestinations.Catalogue> {
                            CatalogScreen(goToRecording = {
                                navController.navigate(NavigationDestinations.Recording)
                            })
                        }
                        composable<NavigationDestinations.Recording> {
                            if (permissionsController.showRationaleDialog.value) {
                                RecordingPermissionRationaleDialog(
                                    onConfirm = {
                                        permissionsController.requestPermissionsIfNeeded(
                                            informingUser = true
                                        )
                                    },
                                    goBack = {
                                        navController.popBackStack()
                                        permissionsController.showRationaleDialog.value = false
                                    }
                                )
                            }
                            val cameraController = remember {
                                LifecycleCameraController(applicationContext).apply {
                                    setEnabledUseCases(CameraController.VIDEO_CAPTURE)
                                }
                            }
                            RecordingScreen(
                                cameraController = cameraController,
                                onComplete = navController::popBackStack
                            )
                        }
                    }
                }
            }
        }
    }
}