package com.fedchanka.journal.presentation.catalog.component

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.media3.exoplayer.ExoPlayer

@Composable
fun rememberExoPlayerPool(): ExoPlayerPool {
    val context = LocalContext.current
    val pool = remember { ExoPlayerPool(context) }
    DisposableEffect(Unit) {
        onDispose { pool.releaseAll() }
    }
    return pool
}

@Composable
fun ExoPlayerPool.loanPlayer(key: Any): ExoPlayer {
    val player = remember(key) { acquire() }
    DisposableEffect(player) {
        onDispose { release(player) }
    }
    return player
}

class ExoPlayerPool(private val context: Context) {

    private data class PlayerHolder(val player: ExoPlayer, var isUsed: Boolean)

    private val players = mutableListOf<PlayerHolder>()

    fun acquire(): ExoPlayer {
        val holder = players.firstOrNull { !it.isUsed }
        return if (holder != null) {
            holder.isUsed = true
            holder.player
        } else {
            val player = ExoPlayer.Builder(context).build()
            players.add(PlayerHolder(player, isUsed = true))
            player
        }
    }

    fun release(player: ExoPlayer) {
        player.stop()
        player.clearMediaItems()
        players.find { it.player == player }?.isUsed = false
    }

    fun releaseAll() {
        players.forEach { it.player.release() }
        players.clear()
    }
}
