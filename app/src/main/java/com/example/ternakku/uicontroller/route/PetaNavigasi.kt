package com.example.ternakku.uicontroller.route

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.ternakku.repositori.ContainerApp
import com.example.ternakku.uicontroller.view.*

@Composable
fun DataTernakApp(
    container: ContainerApp,
    modifier: Modifier = Modifier
) {

    val navController = rememberNavController()

    val kembaliKeHome: () -> Unit = {
        navController.navigate(DestinasiHome.route) {
            popUpTo(DestinasiHome.route) {
                inclusive = true
            }
            launchSingleTop = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = DestinasiLogin.route,
        modifier = modifier
    ) {

        composable(DestinasiLogin.route) {

            LoginScreen(
                navigateToHome = {

                    navController.navigate(
                        DestinasiHome.route
                    ) {
                        popUpTo(DestinasiLogin.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(DestinasiHome.route) {

            HomeScreen(
                navigateToItemEntry = {

                    navController.navigate(
                        DestinasiEntry.route
                    )
                },
                navigateToItemDetail = { id ->

                    navController.navigate(
                        "${DestinasiDetail.route}/$id"
                    )
                },
                onLogout = {

                    container.repositoryAuth.logout()

                    navController.navigate(
                        DestinasiLogin.route
                    ) {
                        popUpTo(DestinasiHome.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(DestinasiEntry.route) {

            EntryTernakScreen(
                navigateBack = kembaliKeHome
            )
        }

        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) {

            DetailTernakScreen(
                navigateToEditItem = { id ->

                    navController.navigate(
                        "${DestinasiEdit.route}/$id"
                    )
                },
                navigateBack = kembaliKeHome
            )
        }

        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) {

            EditTernakScreen(
                navigateBack = kembaliKeHome
            )
        }
    }
}