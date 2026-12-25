package com.example.frog

import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp

val Blue = Color(0xFF91ACC8)
val Gray = Color(0xFFD3D5DB)
val Back = Color(0xFFF5F6F7)

@Composable
fun Label(text: String, color: Color = Blue, size: Int = 13, modifier: Modifier = Modifier) =
    Text(text, modifier, color, fontSize = size.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)

@Composable
fun Ic(icon: ImageVector, tint: Color = Blue, modifier: Modifier = Modifier) =
    Icon(icon, null, modifier, tint)