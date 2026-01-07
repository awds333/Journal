package com.fedchanka.journal.domain.usecase

import androidx.core.net.toUri
import com.fedchanka.journal.domain.FileRepository
import com.fedchanka.journal.domain.RecordRepository
import java.io.File

class DeleteRecordUseCase(
    private val recordRepository: RecordRepository,
    private val fileRepository: FileRepository
) {
    suspend operator fun invoke(id: String) {
        recordRepository.getById(id)?.let { record ->
            fileRepository.deleteFile(record.uri)
            recordRepository.deleteRecord(id)
        }
    }
}
