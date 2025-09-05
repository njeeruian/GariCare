package com.example.garicare.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.garicare.ui.screens.SecondaryloginScreen
import com.example.garicare.ui.theme.screens.car.CarDashboardScreen
import com.example.garicare.ui.theme.screens.car.UpdateCarScreen
import com.example.garicare.ui.theme.screens.service.ServiceFormScreen
import com.example.garicare.ui.theme.screens.dashboard.DashboardScreenA
import com.example.garicare.ui.theme.screens.dashboard.DashboardScreenB
import com.example.garicare.ui.theme.screens.login.loginScreen
import com.example.registerscreen.RegisterScreen
import com.example.garicare.ui.theme.screens.service.EditServiceFormScreen
import com.example.garicare.ui.theme.screens.service.ServiceListScreen
import com.example.garicare.ui.theme.screens.car.AddCarScreen

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_DASHBOARD_A,
) {
    NavHost(navController = navController, startDestination = startDestination) {

        composable(ROUTE_LOGIN) { loginScreen(navController) }
        composable(ROUTE_REGISTER) { RegisterScreen(navController) }
        composable(ROUTE_DASHBOARD_B) { DashboardScreenB(navController) }
        composable(ROUTE_SEC_LOGIN) { SecondaryloginScreen(navController) }
        composable(ROUTE_SERVICE_FORM) { ServiceFormScreen(navController) }
        composable(ROUTE_DASHBOARD_A) { DashboardScreenA(navController) }
        composable(ROUTE_ADD_SERVICE) { ServiceFormScreen(navController) }
        composable(ROUTE_VIEW_SERVICE) { ServiceListScreen(navController) }
        composable(ROUTE_VIEW_CAR) { CarDashboardScreen(navController) }

        composable(
            "$ROUTE_EDIT_CAR/{carId}",
            arguments = listOf(navArgument("carId") { type = NavType.StringType })
        ) { backStackEntry ->
            val carId = backStackEntry.arguments?.getString("carId")!!
            UpdateCarScreen(navController, carId)
        }


        composable(ROUTE_ADD_CAR) { AddCarScreen(navController) }

        composable(
            "$ROUTE_EDIT_SERVICE/{serviceId}",
            arguments = listOf(navArgument("serviceId") { type = NavType.StringType })
        ) { backStackEntry ->
            val serviceId = backStackEntry.arguments?.getString("serviceId")!!
            EditServiceFormScreen(navController = navController, serviceId = serviceId)
        }
    }
}