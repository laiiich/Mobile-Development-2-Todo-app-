package com.example.todotracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.todotracker.navigation.AppNavigation
import com.example.todotracker.ui.theme.TodoTrackerTheme
import com.example.todotracker.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodoTrackerTheme {
                val navController = rememberNavController()
                val taskViewModel: TaskViewModel = viewModel()
                
                AppNavigation(
                    navController = navController,
                    taskViewModel = taskViewModel
                )
            }
        }
    }
}