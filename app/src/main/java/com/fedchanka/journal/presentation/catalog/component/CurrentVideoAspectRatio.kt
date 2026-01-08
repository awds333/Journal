package com.fedchanka.journal.presentation.catalog.component

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
import androidx.media3.exoplayer.ExoPlayer

@Composable
fun ExoPlayer.currentVideoAspectRatio(): Float {
    var videoSize by remember { mutableStateOf(VideoSize.UNKNOWN) }

    DisposableEffect(this) {
        val listener = object : Player.Listener {
            override fun onVideoSizeChanged(size: VideoSize) {
                videoSize = size
            }
        }
        addListener(listener)
        onDispose {
            removeListener(listener)
        }
    }

    return if (videoSize.height > 0) {
        videoSize.width.toFloat() / videoSize.height
    } else {
        1f
    }
}
