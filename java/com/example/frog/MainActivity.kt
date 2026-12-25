package com.example.frog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var screen by rememberSaveable { mutableIntStateOf(0) }

            BackHandler(enabled = screen > 0) { screen-- }

            when (screen) {
                0 -> WelcomeScreen(onSignUp = { screen = 1 })
                1 -> PlayerScreen(onNext = { screen = 2 })
                else -> ProductScreen()
            }
        }
    }
}
