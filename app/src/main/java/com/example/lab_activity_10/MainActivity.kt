package com.example.lab_activity_10

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.lab_activity_10.ui.ChatScreen
import com.example.lab_activity_10.ui.theme.Labactivity10Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Labactivity10Theme {
                ChatScreen()
            }
        }
    }
}
