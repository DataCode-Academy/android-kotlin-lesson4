package com.example.androidkotlinlesson4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.androidkotlinlesson4.navigation.NavigationGraph
import com.example.androidkotlinlesson4.ui.theme.AndroidKotlinLesson4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidKotlinLesson4Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Create NavController - manages navigation state
                    val navController = rememberNavController()

                    // NavigationGraph defines all routes and composable screens
                    NavigationGraph(navController = navController)
                }
            }
        }
    }
}
