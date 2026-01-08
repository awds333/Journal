package com.fedchanka.journal.presentation.catalog.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.compose.PlayerSurface
import com.fedchanka.journal.domain.model.Recording

@Composable
fun RecordItem(
    record: Recording,
    player: ExoPlayer,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier
            .aspectRatio(player.currentVideoAspectRatio())
            .clip(RoundedCornerShape(8.dp))
            .clickable {
                if (player.isPlaying) {
                    player.pause()
                } else {
                    player.play()
                }
            }
    ) {
        LaunchedEffect(record.uri) {
            player.setMediaItem(MediaItem.fromUri(record.uri))
            player.prepare()
        }
        PlayerSurface(player, Modifier.matchParentSize())
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            if (record.description.isNotEmpty()) {
                Text(
                    text = record.description,
                    color = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.padding(24.dp)
                )
            }

            OutlinedButton(onDelete, Modifier.padding(24.dp)) {
                Text("Delete", color = MaterialTheme.colorScheme.onPrimary)
            }
        }
    }
}