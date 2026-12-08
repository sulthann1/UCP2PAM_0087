package com.example.ternakku.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ternakku.TernakKuApplication
import com.example.ternakku.ui.view.DetailScreen
import com.example.ternakku.ui.view.EditScreen
import com.example.ternakku.ui.view.EntryScreen
import com.example.ternakku.ui.view.HomeScreen
import com.example.ternakku.ui.view.LoginScreen
import com.example.ternakku.ui.view.RegisterScreen

@Composable
fun TernakKuApp(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    val app = LocalContext.current.applicationContext as TernakKuApplication
    val startDest = if (app.container.tokenManager.getToken().isNullOrBlank()) {
        DestinasiLogin.route
    } else {
        DestinasiHome.route
    }

    NavHost(
        navController = navController,
        startDestination = startDest,
        modifier = modifier
    ) {
        composable(DestinasiLogin.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(DestinasiHome.route) {
                        popUpTo(DestinasiLogin.route) { inclusive = true }
                    }
                },
                onNavigateRegister = { navController.navigate(DestinasiRegister.route) }
            )
        }
        composable(DestinasiRegister.route) {
            RegisterScreen(
                onRegisterSuccess = { navController.popBackStack() },
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(DestinasiHome.route) {
            HomeScreen(
                onAddClick = { navController.navigate(DestinasiEntry.route) },
                onItemClick = { id -> navController.navigate("${DestinasiDetail.route}/$id") },
                onLogout = {
                    navController.navigate(DestinasiLogin.route) {
                        popUpTo(DestinasiHome.route) { inclusive = true }
                    }
                }
            )
        }
        composable(DestinasiEntry.route) {
            EntryScreen(
                onNavigateBack = {
                    navController.navigate(DestinasiHome.route) {
                        popUpTo(DestinasiHome.route) { inclusive = true }
                    }
                }
            )
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.HEWAN_ID_ARG) { type = NavType.IntType })
        ) {
            DetailScreen(
                onEditClick = { id -> navController.navigate("${DestinasiEdit.route}/$id") },
                onNavigateBack = {
                    navController.navigate(DestinasiHome.route) {
                        popUpTo(DestinasiHome.route) { inclusive = true }
                    }
                }
            )
        }
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.HEWAN_ID_ARG) { type = NavType.IntType })
        ) {
            EditScreen(
                onNavigateBack = {
                    navController.navigate(DestinasiHome.route) {
                        popUpTo(DestinasiHome.route) { inclusive = true }
                    }
                }
            )
        }
    }
}