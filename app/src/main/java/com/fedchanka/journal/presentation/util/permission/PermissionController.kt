package com.fedchanka.journal.presentation.util.permission

import android.Manifest.permission.CAMERA
import android.Manifest.permission.RECORD_AUDIO
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.core.content.ContextCompat

class ActivityPermissionController(
    private val activity: ComponentActivity,
    private val permissions: Array<String> = arrayOf(CAMERA, RECORD_AUDIO)
) : PermissionController {

    override val showRationaleDialog = mutableStateOf(false)

    private val permissionLauncher = activity.registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { result ->
            showRationaleDialog.value = result.values.contains(false)
        }

    override fun hasPermissions(): Boolean {
        return permissions.all {
            ContextCompat.checkSelfPermission(activity, it) == PackageManager.PERMISSION_GRANTED
        }
    }

    override fun requestPermissionsIfNeeded(informingUser: Boolean) {
        if (hasPermissions()) {
            showRationaleDialog.value = false
            return
        }
        if (informingUser) {
            showRationaleDialog.value = false
            if (shouldShowRationale()) {
                permissionLauncher.launch(permissions)
            } else {
                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                    data = Uri.fromParts("package", activity.packageName, null)
                }
                activity.startActivity(intent)
            }
        } else {
            if (shouldShowRationale()) {
                showRationaleDialog.value = true
            } else {
                permissionLauncher.launch(permissions)
            }
        }
    }

    private fun shouldShowRationale(): Boolean = permissions.any {
        activity.shouldShowRequestPermissionRationale(it)
    }
}

val LocalPermissionController = staticCompositionLocalOf<PermissionController> { Stub }

interface PermissionController {
    val showRationaleDialog: MutableState<Boolean>
    fun hasPermissions(): Boolean
    fun requestPermissionsIfNeeded(informingUser: Boolean = false)
}

private object Stub : PermissionController {
    override fun hasPermissions() = error("PermissionController is not provided")
    override fun requestPermissionsIfNeeded(informingUser: Boolean) = error("PermissionController is not provided")
    override val showRationaleDialog: MutableState<Boolean>
        get() = error("PermissionController is not provided")
}
