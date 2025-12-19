package com.example.petcommunity.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.petcommunity.ui.screens.auth.LoginScreen
import com.example.petcommunity.ui.screens.auth.RegisterScreen
import com.example.petcommunity.ui.screens.community.CommunityScreen
import com.example.petcommunity.ui.screens.profile.ProfileScreen
import com.example.petcommunity.ui.screens.shop.ShopScreen

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object Community : Screen("community")
    object Shop : Screen("shop")
    object Profile : Screen("profile")
}

@Composable
fun MainNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Community.route  // 暂时直接进入社区页
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = { navController.navigate(Screen.Community.route) },
                onNavigateToRegister = { navController.navigate(Screen.Register.route) }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = { navController.navigate(Screen.Login.route) },
                onNavigateToLogin = { navController.popBackStack() }
            )
        }

        composable(Screen.Community.route) {
            CommunityScreen(
                onNavigateToShop = { navController.navigate(Screen.Shop.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) }
            )
        }

        composable(Screen.Shop.route) {
            ShopScreen()
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                onLogout = { navController.navigate(Screen.Login.route) }
            )
        }
    }
}