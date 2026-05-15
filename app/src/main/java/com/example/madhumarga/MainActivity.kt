package com.example.madhumarga

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.madhumarga.ui.Screen
import com.example.madhumarga.ui.screens.AddHiveScreen
import com.example.madhumarga.ui.screens.HiveDetailScreen
import com.example.madhumarga.ui.screens.HiveListScreen
import com.example.madhumarga.ui.theme.MadhuMargaTheme
import com.example.madhumarga.viewmodel.HiveViewModel

class MainActivity : ComponentActivity() {

    private val hiveViewModel: HiveViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MadhuMargaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = Screen.HiveList.route
                    ) {
                        composable(Screen.HiveList.route) {
                            HiveListScreen(
                                viewModel = hiveViewModel,
                                onAddHive = { navController.navigate(Screen.AddHive.route) },
                                onHiveClick = { hiveId ->
                                    navController.navigate(Screen.HiveDetail.createRoute(hiveId))
                                }
                            )
                        }

                        composable(Screen.AddHive.route) {
                            AddHiveScreen(
                                viewModel = hiveViewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(
                            route = Screen.HiveDetail.route,
                            arguments = listOf(navArgument("hiveId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val hiveId = backStackEntry.arguments?.getInt("hiveId") ?: return@composable
                            HiveDetailScreen(
                                hiveId = hiveId,
                                viewModel = hiveViewModel,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
