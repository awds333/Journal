package com.fedchanka.journal.presentation.util

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.lifecycle.Lifecycle.Event
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import kotlinx.coroutines.launch

@Composable
fun LifecycleStartEffect(action: suspend () -> Unit) {
    LifecycleEffect { event ->
        if (event == Event.ON_START) {
            action()
        }
    }
}

@Composable
fun LifecycleEffect(effect: suspend (Event) -> Unit) {
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    val scope = rememberCoroutineScope()

    DisposableEffect(effect, lifecycle) {
        val observer = LifecycleEventObserver { _, event ->
            scope.launch { effect(event) }
        }
        lifecycle.addObserver(observer)
        onDispose {
            lifecycle.removeObserver(observer)
        }
    }
}
