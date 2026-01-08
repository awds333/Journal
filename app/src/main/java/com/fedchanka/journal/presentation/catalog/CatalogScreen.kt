package com.fedchanka.journal.presentation.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fedchanka.journal.presentation.catalog.component.CatalogLoaded
import org.koin.androidx.compose.koinViewModel

@Composable
fun CatalogScreen(
    goToRecording: () -> Unit,
    viewModel: CatalogViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primary),
        floatingActionButton = {
            FloatingActionButton(
                onClick = goToRecording
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Add recording"
                )
            }
        }
    ) { paddingValues ->
        when (val currentState = state) {
            CatalogState.Loading -> Unit
            is CatalogState.Loaded -> CatalogLoaded(
                state = currentState,
                onEvent = viewModel::handleEvent,
                contentPadding = paddingValues,
                modifier = Modifier.fillMaxSize()
                    .padding(horizontal = 12.dp)
            )
        }
    }
}
