package com.fedchanka.journal.domain

import android.net.Uri

interface RecordRepository {
    suspend fun saveRecord(uri: Uri, name: String)
}