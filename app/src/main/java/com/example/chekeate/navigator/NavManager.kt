package com.example.chekeate.navigator

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.chekeate.onboarding.MainOnBoarding
import com.example.chekeate.viewModel.DatosViewModel
import com.example.chekeate.viewModel.RegistroViewModel
import com.example.chekeate.views.EditarRegistroView
import com.example.chekeate.views.HistorialView
import com.example.chekeate.views.InicioView
import com.example.chekeate.views.NuevoRegistroView

@Composable
fun NavManager(
    datosVM: DatosViewModel,
    registroVM: RegistroViewModel,
    startDestination: String
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable("OnBoarding") {
            MainOnBoarding(
                onFinish = {
                    datosVM.completarOnBoarding()
                    navController.navigate("Inicio") {
                        popUpTo("OnBoarding") { inclusive = true }
                    }
                }
            )
        }
        composable("Inicio") {
            InicioView(navController = navController, datosVM = datosVM)
        }
        composable("Historial") {
            HistorialView(navController = navController, datosVM = datosVM)
        }
        composable("Nuevo") {
            NuevoRegistroView(navController = navController, registroVM = registroVM)
        }
        composable(
            route = "Editar/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            EditarRegistroView(
                navController = navController,
                registroVM = registroVM,
                id = id
            )
        }
    }
}
