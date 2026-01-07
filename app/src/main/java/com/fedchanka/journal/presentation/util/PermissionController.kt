package com.fedchanka.journal.presentation.util

import android.Manifest.permission.CAMERA
import android.Manifest.permission.RECORD_AUDIO
import android.content.pm.PackageManager
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.core.content.ContextCompat
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ActivityPermissionController(
    private val activity: ComponentActivity,
    private val permissions: Array<String> = arrayOf(CAMERA, RECORD_AUDIO)
) : PermissionController {

    private var permissionLauncher: ActivityResultLauncher<Array<String>>? = null

    private var activeDeferred: CompletableDeferred<Boolean>? = null

    init {
        permissionLauncher = activity.registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { result ->
            val currentDeferred = activeDeferred
            activeDeferred = null

            currentDeferred?.complete(result.all{ it.value })
        }
    }

    override fun hasPermissions(): Boolean {
        return permissions.all {
            ContextCompat.checkSelfPermission(activity, it) == PackageManager.PERMISSION_GRANTED
        }
    }

    override suspend fun requestPermissionsIfNeeded(): Boolean {
        if (hasPermissions()) return true

        val deferred = activeDeferred ?: withContext(Dispatchers.Main.immediate) {
            activeDeferred ?: run {
                val newDeferred = CompletableDeferred<Boolean>()
                activeDeferred = newDeferred
                permissionLauncher?.launch(permissions)
                newDeferred
            }
        }

        return deferred.await()
    }
}

val LocalPermissionController = staticCompositionLocalOf<PermissionController> { Stub }

interface PermissionController {
    fun hasPermissions(): Boolean
    suspend fun requestPermissionsIfNeeded(): Boolean
}

private object Stub : PermissionController {
    override fun hasPermissions(): Boolean = error("PermissionController is not provided")
    override suspend fun requestPermissionsIfNeeded() =
        error("PermissionController is not provided")
}
