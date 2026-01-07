package com.fedchanka.journal.presentation.catalog.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.compose.PlayerSurface
import com.fedchanka.journal.domain.model.Recording

@Composable
fun RecordItem(record: Recording, onDelete: () -> Unit, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var videoSize by remember { mutableStateOf(VideoSize.UNKNOWN) }

    val player = remember {
        ExoPlayer.Builder(context).build()
    }

    DisposableEffect(player) {
        val listener = object : Player.Listener {
            override fun onVideoSizeChanged(size: VideoSize) {
                videoSize = size
            }
        }
        player.addListener(listener)
        onDispose {
            player.removeListener(listener)
            player.release()
        }
    }

    val mediaItem = remember(record.uri) {
        MediaItem.fromUri(record.uri)
    }

    LaunchedEffect(mediaItem) {
        player.setMediaItem(mediaItem)
        player.prepare()
    }

    val aspectRatio = if (videoSize.height > 0) {
        (videoSize.width.toFloat() / videoSize.height)
    } else {
        1f
    }

    PlayerSurface(
        modifier = modifier
            .aspectRatio(aspectRatio)
            .clickable {
                if (player.isPlaying) {
                    player.pause()
                } else {
                    player.play()
                }
            },
        player = player
    )
}