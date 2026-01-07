package com.fedchanka.journal.presentation.catalog

sealed interface CatalogEvent

data class DeleteRecord(val id: String) : CatalogEvent
