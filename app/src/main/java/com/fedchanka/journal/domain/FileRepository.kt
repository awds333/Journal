package com.fedchanka.journal.domain

import android.net.Uri
import androidx.camera.video.FileOutputOptions

interface FileRepository {
    fun fileOutputOptions(): FileOutputOptions
    suspend fun deleteFile(uri: Uri)
}