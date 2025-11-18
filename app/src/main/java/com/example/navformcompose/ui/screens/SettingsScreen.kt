package com.example.navformcompose.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
fun SettingsScreen(navController: NavController) {
    val context = LocalContext.current
    val user = remember { UserRepository.loadUser(context) }
    var darkMode by remember { mutableStateOf(user?.darkMode ?: false) }
    var fontScale by remember { mutableStateOf(user?.fontScale ?: 1f) }

    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Beállítások", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Sötét mód")
            Spacer(Modifier.width(8.dp))
            Switch(checked = darkMode, onCheckedChange = { darkMode = it })
        }

        Spacer(Modifier.height(16.dp))

        Text("Betűméret: %.1fx".format(fontScale))
        Slider(value = fontScale, onValueChange = { fontScale = it }, valueRange = 0.8f..1.5f)

        Spacer(Modifier.height(20.dp))
        Button(onClick = {
            if (user != null) {
                user.darkMode = darkMode
                user.fontScale = fontScale
                UserRepository.saveUser(context, user)
            }
            navController.popBackStack()
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Mentés")
        }
    }
}