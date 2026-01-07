package com.fedchanka.journal.presentation.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fedchanka.journal.domain.RecordRepository
import com.fedchanka.journal.domain.usecase.DeleteRecordUseCase
import kotlinx.collections.immutable.toPersistentList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CatalogViewModel(
    private val recordRepository: RecordRepository,
    private val deleteRecordUseCase: DeleteRecordUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<CatalogState>(CatalogState.Loading)
    val state = _state.onStart {
        viewModelScope.launch {
            recordRepository.getAllRecords().collect { records ->
                println(records.size)
                _state.value = CatalogState.Loaded(records.toPersistentList())
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Lazily,
        initialValue = CatalogState.Loading
    )

    fun handleEvent(event: CatalogEvent) {
        when (event) {
            is DeleteRecord -> deleteRecord(event.id)
        }
    }

    private fun deleteRecord(id: String) = viewModelScope.launch {
        deleteRecordUseCase(id)
    }
}
