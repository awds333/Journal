package com.fedchanka.journal.domain.usecase

import com.fedchanka.journal.domain.FileRepository
import com.fedchanka.journal.domain.RecordRepository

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
