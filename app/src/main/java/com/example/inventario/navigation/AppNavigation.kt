package com.example.inventario.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.inventario.screen.*

object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val HOME = "home"

    const val USERS = "users"
    const val ADD_USER = "add_user"

    const val PRODUCTS = "products"
    const val ADD_PRODUCT = "add_product"
}

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {

        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }

        composable(Routes.REGISTER) {
            RegisterScreen(navController)
        }

        composable(Routes.HOME) {
            HomeScreen(navController)
        }

        composable(Routes.USERS) {
            UsersScreen(navController)
        }

        composable(Routes.ADD_USER) {
            AddUserScreen(navController)
        }

        composable(Routes.PRODUCTS) {
            ProductsScreen(navController)
        }

        composable(Routes.ADD_PRODUCT) {
            AddProductScreen(navController)
        }
    }
}