package com.fedchanka.journal.domain.usecase

import android.net.Uri
import com.fedchanka.journal.domain.RecordRepository
import com.fedchanka.journal.domain.RecordMetadataRetriever

class SaveRecordUseCase(
    private val recordRepository: RecordRepository,
    private val metadataRetriever: RecordMetadataRetriever
) {
    suspend operator fun invoke(uri: Uri, description: String) {
        val metadata = metadataRetriever.metadata(uri)
        recordRepository.saveRecord(uri, description, metadata)
    }
}
