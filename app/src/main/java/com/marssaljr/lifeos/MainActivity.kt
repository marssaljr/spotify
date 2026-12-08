package com.marssaljr.lifeos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.Color
import com.marssaljr.lifeos.ui.theme.LifeosTheme

val mainColor = Color.hsl(141f, 0.73f, 0.42f)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LifeosTheme {
                Scaffolded()
            }
        }
    }
}