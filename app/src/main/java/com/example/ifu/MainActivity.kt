package com.example.ifu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.ifu.ui.registration.RegistrationRoute
import com.example.ifu.ui.theme.IFUTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IFUTheme {
                RegistrationRoute()
            }
        }
    }
}

