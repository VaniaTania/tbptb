package com.example.tbptb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tbptb.ui.theme.*
import com.example.tbptb.viewmodel.MentoringViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TBPTPBTheme {
                val navController = rememberNavController()
                val viewModel: MentoringViewModel = viewModel()

                NavHost(navController = navController, startDestination = "jadwal") {
                    composable("jadwal") {
                        JadwalMentoringScreen(
                            onNavigate = { navController.navigate(it) },
                            viewModel = viewModel
                        )
                    }

                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun JadwalPreview() {
    TBPTPBTheme {
        JadwalMentoringScreen(
            onNavigate = TODO()
        )
    }
}