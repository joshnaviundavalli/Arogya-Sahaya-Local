package com.example.arogyasahaya

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.unit.dp
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.arogyasahaya.ui.HealthViewModel
import com.example.arogyasahaya.ui.screens.*
import com.example.arogyasahaya.ui.theme.ArogyaSahayaTheme

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
    object Medication : Screen("meds", "Meds", Icons.Default.MedicalServices)
    object Vitals : Screen("vitals", "Vitals", Icons.Default.Favorite)
    object ASHA : Screen("asha", "ASHA", Icons.Default.CalendarMonth)
    object Emergency : Screen("sos", "SOS", Icons.Default.Warning)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 101)
            }
        }
        
        setContent {
            ArogyaSahayaTheme {
                val navController = rememberNavController()
                val viewModel: HealthViewModel = viewModel()
                val items = listOf(Screen.Profile, Screen.Medication, Screen.Vitals, Screen.ASHA, Screen.Emergency)

                Scaffold(
                    bottomBar = {
                        NavigationBar(containerColor = MaterialTheme.colorScheme.primaryContainer) {
                            val navBackStackEntry by navController.currentBackStackEntryAsState()
                            val currentDestination = navBackStackEntry?.destination
                            items.forEach { screen ->
                                NavigationBarItem(
                                    icon = { Icon(screen.icon, contentDescription = null, modifier = Modifier.padding(4.dp)) },
                                    label = { Text(screen.label, style = MaterialTheme.typography.labelLarge) },
                                    selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                                    onClick = {
                                        navController.navigate(screen.route) {
                                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(navController, startDestination = Screen.Profile.route, Modifier.padding(innerPadding)) {
                        composable(Screen.Profile.route) { ProfileScreen(viewModel) }
                        composable(Screen.Medication.route) { MedicationScreen(viewModel) }
                        composable(Screen.Vitals.route) { VitalLogScreen(viewModel) }
                        composable(Screen.ASHA.route) { ASHAConnectScreen(viewModel) }
                        composable(Screen.Emergency.route) { EmergencyScreen() }
                    }
                }
            }
        }
    }
}
