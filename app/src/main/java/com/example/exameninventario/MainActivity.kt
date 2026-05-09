package com.example.exameninventario

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                InventoryApp()
            }
        }
    }
}

@Composable
fun InventoryApp(viewModel: InventoryViewModel = viewModel()) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "ScreenInventory") {
        composable("ScreenInventory") { ScreenInventory(navController, viewModel) }
        composable("ScreenAddProduct") { ScreenAddProduct(navController, viewModel) }

    }
}