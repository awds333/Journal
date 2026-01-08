package com.fedchanka.journal.domain

import android.net.Uri
import com.fedchanka.journal.domain.model.Recording
import com.fedchanka.journal.domain.model.RecordingMetadata
import kotlinx.coroutines.flow.Flow

interface RecordRepository {
    suspend fun saveRecord(uri: Uri, description: String, metadata: RecordingMetadata?)
    suspend fun deleteRecord(id: String)
    suspend fun getById(id: String): Recording?
    fun getAllRecords(): Flow<List<Recording>>
}