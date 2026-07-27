package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.*
import com.example.ui.theme.DataLensTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DataLensTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                
                val showBottomNav = currentRoute in listOf("home", "dashboard", "insights", "profile")

                Scaffold(
                    bottomBar = {
                        if (showBottomNav) {
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface,
                                tonalElevation = 8.dp
                            ) {
                                NavigationBarItem(
                                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                                    label = { Text("Home") },
                                    selected = currentRoute == "home",
                                    onClick = { 
                                        navController.navigate("home") { 
                                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        } 
                                    }
                                )
                                NavigationBarItem(
                                    icon = { Icon(Icons.Default.Dashboard, contentDescription = "Dashboard") },
                                    label = { Text("Dashboard") },
                                    selected = currentRoute == "dashboard",
                                    onClick = { 
                                        navController.navigate("dashboard") { 
                                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        } 
                                    }
                                )
                                NavigationBarItem(
                                    icon = { Icon(Icons.Default.Search, contentDescription = "Insights") },
                                    label = { Text("NLQ") },
                                    selected = currentRoute == "insights",
                                    onClick = { 
                                        navController.navigate("insights") { 
                                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        } 
                                    }
                                )
                                NavigationBarItem(
                                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                                    label = { Text("Profile") },
                                    selected = currentRoute == "profile",
                                    onClick = { 
                                        navController.navigate("profile") { 
                                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        } 
                                    }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        NavHost(navController = navController, startDestination = "home") {
                            composable("home") {
                                HomeScreen(
                                    onNavigateToUpload = { navController.navigate("upload") },
                                    onNavigateToDashboard = { navController.navigate("dashboard") }
                                )
                            }
                            composable("upload") {
                                UploadScreen(
                                    onAnalyze = { navController.navigate("processing") }
                                )
                            }
                            composable("processing") {
                                ProcessingScreen(
                                    onComplete = { navController.navigate("report") {
                                        popUpTo("upload") { inclusive = true }
                                    } }
                                )
                            }
                            composable("report") {
                                ReportScreen(
                                    onViewDashboard = { navController.navigate("dashboard") {
                                        popUpTo("home")
                                    } }
                                )
                            }
                            composable("dashboard") {
                                DashboardScreen()
                            }
                            composable("insights") {
                                InsightsScreen()
                            }
                            composable("profile") {
                                ProfileScreen()
                            }
                        }
                    }
                }
            }
        }
    }
}
