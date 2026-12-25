package com.example.frog

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DragHandle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun WelcomeScreen(onSignUp: () -> Unit) {
    Box(Modifier.fillMaxSize()) {
        Image(painterResource(R.drawable.headphones_man), null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)

        Row(Modifier.fillMaxWidth().statusBarsPadding().padding(24.dp), Arrangement.SpaceBetween) {
            Label("NURO")
            Ic(Icons.Rounded.DragHandle)
        }

        Column(Modifier.align(Alignment.CenterStart).padding(24.dp)) {
            listOf("KITCHEN", "HOME", "—ELECTRONICS", "SPORT", "EXHIBITIONS").forEach {
                Label(it, if (it.startsWith("—")) Blue else Gray)
            }
        }

        Button(
            onClick = onSignUp,
            modifier = Modifier.align(Alignment.BottomCenter).navigationBarsPadding()
                .padding(24.dp).fillMaxWidth().height(64.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Blue)
        ) { Label("SIGN UP WITH EMAIL", Color.White) }
    }
}