package com.fedchanka.journal.data

import android.net.Uri
import androidx.camera.video.FileOutputOptions
import androidx.core.net.toFile
import com.fedchanka.journal.domain.FileRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class FileRepositoryImpl(
    private val recordingsDirectory: File,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) : FileRepository {
    override fun fileOutputOptions(): FileOutputOptions {
        return FileOutputOptions.Builder(
            File(
                recordingsDirectory,
                "REC_${System.currentTimeMillis()}.mp4"
            )
        ).build()
    }

    override suspend fun deleteFile(uri: Uri) {
        withContext(dispatcher) {
            uri.toFile().delete()
        }
    }
}