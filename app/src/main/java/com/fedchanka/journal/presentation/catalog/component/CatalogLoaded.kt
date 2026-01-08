package com.fedchanka.journal.presentation.catalog.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.fedchanka.journal.domain.model.Recording
import com.fedchanka.journal.presentation.catalog.CatalogEvent
import com.fedchanka.journal.presentation.catalog.CatalogState
import com.fedchanka.journal.presentation.catalog.DeleteRecord

@Composable
fun CatalogLoaded(
    state: CatalogState.Loaded,
    onEvent: (CatalogEvent) -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
) {
    val exoPlayerPool = rememberExoPlayerPool()
    LazyColumn(
        modifier = modifier,
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(state.records, key = Recording::id) { record ->
            RecordItem(
                record = record,
                player = exoPlayerPool.loanPlayer(record.id),
                onDelete = { onEvent(DeleteRecord(record.id)) },
                modifier = Modifier.fillMaxWidth()
                    .animateItem()
            )
        }
    }
}
