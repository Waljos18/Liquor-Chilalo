package com.licoreria.chilalo.ui.main

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.licoreria.chilalo.ui.clientes.ClientesScreen
import com.licoreria.chilalo.ui.dashboard.DashboardScreen
import com.licoreria.chilalo.ui.inventario.InventarioScreen
import com.licoreria.chilalo.ui.productos.ProductosScreen
import com.licoreria.chilalo.ui.ventas.VentasScreen

private sealed class MainTab(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    object Dashboard : MainTab("dashboard", "Inicio", Icons.Default.Home)
    object Ventas : MainTab("ventas", "Ventas", Icons.Default.Receipt)
    object Inventario : MainTab("inventario", "Inventario", Icons.Default.Inventory2)
    object Productos : MainTab("productos", "Productos", Icons.Default.ShoppingBag)
    object Clientes : MainTab("clientes", "Clientes", Icons.Default.Person)
}

private val tabs = listOf(
    MainTab.Dashboard,
    MainTab.Ventas,
    MainTab.Inventario,
    MainTab.Productos,
    MainTab.Clientes
)

@Composable
fun MainScreen(onLogout: () -> Unit) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEach { tab ->
                    NavigationBarItem(
                        icon = { Icon(tab.icon, contentDescription = tab.label) },
                        label = { Text(tab.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true,
                        onClick = {
                            navController.navigate(tab.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MainTab.Dashboard.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(MainTab.Dashboard.route) { DashboardScreen() }
            composable(MainTab.Ventas.route) { VentasScreen() }
            composable(MainTab.Inventario.route) { InventarioScreen() }
            composable(MainTab.Productos.route) { ProductosScreen() }
            composable(MainTab.Clientes.route) { ClientesScreen() }
        }
    }
}
