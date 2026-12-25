package com.example.frog

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.StarHalf
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun ProductScreen() {
    Column(Modifier.fillMaxSize().background(Back)) {
        Box(Modifier.fillMaxWidth().weight(1f).statusBarsPadding()) {
            Image(painterResource(R.drawable.headphones), null, Modifier.fillMaxSize())
            Label("NURO", modifier = Modifier.padding(24.dp))
            Column(Modifier.align(Alignment.CenterEnd).padding(16.dp)) {
                repeat(3) { Ic(Icons.Rounded.Star) }
                Ic(Icons.AutoMirrored.Rounded.StarHalf)
                Ic(Icons.Rounded.Star, Gray)
            }
        }

        Column(
            Modifier.fillMaxWidth()
                .background(Color.White, RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp))
                .navigationBarsPadding().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Label("Nuro Headphone", Color.Black, 16)
            Label("$1,699")
            Spacer(Modifier.height(24.dp))
            listOf(
                "Brand" to "Nuro",
                "Connections" to "Wired",
                "Model Name" to "960-000733",
                "Color" to "Gray",
                "Form Factor" to "On Ear"
            ).forEach { (name, value) ->
                Row(Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 3.dp), Arrangement.SpaceBetween) {
                    Label(name, Gray, 12)
                    Label(value, Color.Black, 12)
                }
            }
            Spacer(Modifier.height(24.dp))
            OutlinedButton(
                onClick = {},
                modifier = Modifier.fillMaxWidth().height(60.dp),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(2.dp, Blue)
            ) { Label("ADD TO CART") }
        }
    }
}