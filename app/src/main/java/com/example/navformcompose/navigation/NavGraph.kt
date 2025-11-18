package com.example.navformcompose.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navformcompose.data.UserRepository
import com.example.navformcompose.ui.screens.LoginScreen
import com.example.navformcompose.ui.screens.ProfileScreen
import com.example.navformcompose.ui.screens.RegisterScreen
import com.example.navformcompose.ui.screens.SettingsScreen
import com.example.navformcompose.ui.screens.WelcomeScreen


//Ez határozza meg, melyik Composable melyik útvonalon érhető el
@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current

    //automatikus belépés Remember Me alapján

    val user = UserRepository.loadUser(context)
    val remembered = UserRepository.isRemembered(context)
    val startDestination =
        if (user != null && remembered) "welcome/${user.name}" else "login"


    NavHost(navController, startDestination = startDestination) {
        composable("login") { LoginScreen(navController) }
        composable("register") { RegisterScreen(navController) }
        composable("welcome/{name}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            WelcomeScreen(navController,name)
        }
        composable("profile") { ProfileScreen(navController) }
        composable("settings") { SettingsScreen(navController) }
    }
}