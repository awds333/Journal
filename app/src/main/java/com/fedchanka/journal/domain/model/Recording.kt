package com.fedchanka.journal.domain.model

import android.net.Uri

data class Recording(
    val id: String,
    val uri: Uri,
    val description: String,
    val creationTime: Long
)
