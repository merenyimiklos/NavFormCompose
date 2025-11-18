package com.example.navformcompose.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.navformcompose.data.UserRepository

@Composable
fun WelcomeScreen(navController: NavController, name: String) {

    val context = LocalContext.current
    var visible by remember { mutableStateOf(false) }

    // animáció elindítása
    LaunchedEffect(Unit) {
        visible = true
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedVisibility(visible = visible) {
                Text(
                    "Üdv, $name!",
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            Spacer(Modifier.height(16.dp))

            Button(onClick = { navController.navigate("profile") }) {
                Text("Profilom")
            }

            Spacer(Modifier.height(8.dp))

            Button(onClick = { navController.navigate("settings") }) {
                Text("Beállítások")
            }

            Button(onClick = {
                UserRepository.setRememberMe(context, false)
                navController.navigate("login") {
                    popUpTo("welcome/{name}") { inclusive = true }
                }
            }) { Text("Kijelentkezés") }
        }
    }
}