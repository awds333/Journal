package com.fedchanka.journal.presentation.catalog

import com.fedchanka.journal.domain.model.Recording
import kotlinx.collections.immutable.PersistentList

sealed interface CatalogState {
    data object Loading : CatalogState
    data class Loaded(val records: PersistentList<Recording>) : CatalogState
}
