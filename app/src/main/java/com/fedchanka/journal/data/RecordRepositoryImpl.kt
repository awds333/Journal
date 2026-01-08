package com.fedchanka.journal.data

import android.net.Uri
import androidx.core.net.toFile
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.fedchanka.journal.RecordQueries
import com.fedchanka.journal.domain.RecordRepository
import com.fedchanka.journal.domain.model.Recording
import com.fedchanka.journal.domain.model.RecordingMetadata
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.util.UUID
import com.fedchanka.journal.Record as DbRecord

class RecordRepositoryImpl(
    private val recordQueries: RecordQueries,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) : RecordRepository {

    override suspend fun saveRecord(uri: Uri, description: String, metadata: RecordingMetadata?) {
        val time = System.currentTimeMillis()
        val id = UUID.randomUUID().toString()
        recordQueries.insert(
            id = id,
            uri = uri.toString(),
            description = description,
            creation_time = time,
            width = metadata?.width,
            height = metadata?.height
        )
    }

    override suspend fun deleteRecord(id: String) {
        recordQueries.delete(id)
    }

    override suspend fun getById(id: String) = withContext(dispatcher) {
        recordQueries.getById(id)
            .executeAsOneOrNull()
            ?.toDomain()
    }

    override fun getAllRecords(): Flow<List<Recording>> {
        return recordQueries.getAll()
            .asFlow()
            .mapToList(dispatcher)
            .map { dbRecordsList ->
                dbRecordsList.map{ dbRecord -> dbRecord.toDomain() }
            }
    }

    private fun DbRecord.toDomain(): Recording = Recording(
        id = id,
        uri = Uri.parse(uri),
        description = description,
        creationTime = creation_time,
        width = width,
        height = height
    )
}
