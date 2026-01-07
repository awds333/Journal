package com.fedchanka.journal.data

import android.content.Context
import android.net.Uri
import android.widget.Toast
import com.fedchanka.journal.domain.RecordRepository

class RecordRepositoryImpl(
    private val context: Context
) : RecordRepository {
    override suspend fun saveRecord(uri: Uri, name: String) {
        Toast.makeText(context, "Recording saved: $name", Toast.LENGTH_SHORT).show()
    }
}
