package com.example.recipiesapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.Modifier
import com.example.recipiesapi.presentation.navigation.Navigation
import com.example.recipiesapi.ui.theme.RecipiesAPITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecipiesAPITheme {
                App(modifier = Modifier)
            }
        }
    }
}
