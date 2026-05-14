package com.karunada.kala.ui.screens

import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.annotation.OptIn
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.karunada.kala.data.MockData

@Composable
fun EventFeedScreen() {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(MockData.events) { event ->
            VideoItem(event.videoUrl, event.title, event.description)
        }
    }
}

@OptIn(UnstableApi::class)
@Composable
fun VideoItem(url: String, title: String, desc: String) {
    val context = LocalContext.current
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            setMediaItem(MediaItem.fromUri(url))
            prepare()
            playWhenReady = false
        }
    }

    DisposableEffect(Unit) {
        onDispose { exoPlayer.release() }
    }

    Card(modifier = Modifier.padding(16.dp).fillMaxWidth()) {
        Column {
            AndroidView(
                factory = {
                    PlayerView(context).apply {
                        player = exoPlayer
                        layoutParams = FrameLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            600
                        )
                    }
                },
                modifier = Modifier.height(200.dp).fillMaxWidth()
            )
            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = title, style = MaterialTheme.typography.titleLarge)
                Text(text = desc, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
