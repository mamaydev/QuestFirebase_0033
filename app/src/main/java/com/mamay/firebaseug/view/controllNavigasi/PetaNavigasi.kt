package com.mamay.firebaseug.view.controllNavigasi

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mamay.firebaseug.view.DetailSiswaScreen
import com.mamay.firebaseug.view.EditSiswaScreen
import com.mamay.firebaseug.view.EntrySiswaScreen
import com.mamay.firebaseug.view.HomeScreen
import com.mamay.firebaseug.view.route.DestinasiDetail
import com.mamay.firebaseug.view.route.DestinasiEdit
import com.mamay.firebaseug.view.route.DestinasiEntry
import com.mamay.firebaseug.view.route.DestinasiHome

@Composable
fun DataSiswaApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier
) {
    HostNavigasi(navController = navController)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val kembaliKeHome = {
        navController.navigate(DestinasiHome.route) {
            popUpTo(DestinasiHome.route) { inclusive = true }
        }
    }
    NavHost(
        navController = navController,
        startDestination = DestinasiHome.route,
        modifier = modifier
    ) {
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
                navigateToItemUpdate = { navController.navigate("${DestinasiDetail.route}/$it") }
            )
        }
        composable(DestinasiEntry.route) {
            EntrySiswaScreen(navigateBack = kembaliKeHome)
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.itemIdArg) { type = NavType.StringType })
        ) {
            DetailSiswaScreen(
                navigateToEditItem = { navController.navigate("${DestinasiEdit.route}/$it") },
                navigateBack = kembaliKeHome
            )
        }
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.itemIdArg) { type = NavType.StringType })
        ) {
            EditSiswaScreen(
                navigateBack = kembaliKeHome,
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}
