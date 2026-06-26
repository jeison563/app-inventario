package com.example.inventario.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.inventario.repository.UserRepository

@Composable
fun AddUserScreen(navController: NavController) {

    var user by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var msg by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(text = "Agregar Usuario")

        OutlinedTextField(
            value = user,
            onValueChange = { user = it },
            label = { Text("Usuario") }
        )

        OutlinedTextField(
            value = pass,
            onValueChange = { pass = it },
            label = { Text("Contraseña") }
        )

        Button(
            onClick = {
                val r = UserRepository.register(user, pass)

                if (r.isSuccess) {
                    navController.popBackStack()
                } else {
                    msg = r.exceptionOrNull()?.message ?: "Error"
                }
            }
        ) {
            Text("Guardar")
        }

        Text(text = msg)
    }
}