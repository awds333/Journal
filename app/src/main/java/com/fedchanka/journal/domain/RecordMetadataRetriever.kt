package com.fedchanka.journal.domain

import android.content.Context
import android.media.MediaMetadataRetriever
import android.net.Uri
import com.fedchanka.journal.domain.model.RecordingMetadata
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RecordMetadataRetriever(
    private val context: Context,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    suspend fun metadata(uri: Uri): RecordingMetadata? = withContext(dispatcher) {
        runCatching {
            val retriever = MediaMetadataRetriever()
            retriever.setDataSource(context, uri)
            RecordingMetadata(
                width = retriever.intMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH),
                height = retriever.intMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT)
            )
        }.getOrNull()
    }
}

private fun MediaMetadataRetriever.intMetadata(key: Int) =
    extractMetadata(key)?.toIntOrNull()
