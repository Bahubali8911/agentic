package com.pawpatrol.learning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.pawpatrol.learning.screens.*
import com.pawpatrol.learning.ui.theme.PawPatrolTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PawPatrolTheme {
                val nav = rememberNavController()
                NavHost(navController = nav, startDestination = "home") {
                    composable("home")    { HomeScreen(nav) }
                    composable("numbers") { NumbersScreen(nav) }
                    composable("letters") { LettersScreen(nav) }
                    composable("math")    { MathScreen(nav) }
                }
            }
        }
    }
}
