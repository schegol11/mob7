package com.example.frog

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun PlayerScreen(onNext: () -> Unit) {
    Column(Modifier.fillMaxSize().background(Blue), horizontalAlignment = Alignment.CenterHorizontally) {
        Column(
            Modifier.weight(1f).statusBarsPadding().padding(horizontal = 24.dp),
            Arrangement.SpaceEvenly, Alignment.CenterHorizontally
        ) {
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                Ic(Icons.Rounded.MoreVert, Color.White)
                Image(painterResource(R.drawable.avatar), null, Modifier.size(28.dp).clip(CircleShape))
            }
            Label("MUSIC", Color.White, 16)

            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                Ic(Icons.AutoMirrored.Rounded.ArrowBack, Color.White)
                Box(
                    Modifier.size(140.dp, 220.dp).clip(RoundedCornerShape(30.dp)).background(Back),
                    Alignment.Center
                ) { Ic(Icons.Rounded.MusicNote, modifier = Modifier.size(48.dp)) }
                Ic(Icons.AutoMirrored.Rounded.ArrowForward, Color.White, Modifier.clickable(onClick = onNext))
            }

            Label("More Than My\nHometown", Color.White, 16)
            Label("MORGAN WALLEN", Gray, 11)

            Row(verticalAlignment = Alignment.CenterVertically) {
                Label("01:04", Color.White, 10)
                LinearProgressIndicator(
                    progress = { 0.58f },
                    modifier = Modifier.weight(1f).padding(horizontal = 12.dp),
                    color = Gray, trackColor = Color.White
                )
                Label("02:28", Color.White, 10)
            }

            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                Ic(Icons.Rounded.Shuffle, Gray)
                Ic(Icons.Rounded.SkipPrevious, Color.White)
                Box(Modifier.size(80.dp).background(Color.White, CircleShape), Alignment.Center) {
                    Ic(Icons.Rounded.PlayArrow)
                }
                Ic(Icons.Rounded.SkipNext, Color.White)
                Ic(Icons.Rounded.Repeat, Gray)
            }
        }

        Row(
            Modifier.fillMaxWidth()
                .background(Color.White, RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
                .navigationBarsPadding().padding(24.dp),
            Arrangement.SpaceBetween, Alignment.CenterVertically
        ) {
            Ic(Icons.Rounded.Settings, Gray)
            Row {
                Ic(Icons.Rounded.Favorite)
                Label(" Favorite")
            }
            Ic(Icons.AutoMirrored.Rounded.PlaylistAdd, Gray)
        }
    }
}