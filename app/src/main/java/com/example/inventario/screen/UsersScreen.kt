package com.example.inventario.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.inventario.navigation.Routes
import com.example.inventario.repository.UserRepository

@Composable
fun UsersScreen(navController: NavController) {

    var users by remember {
        mutableStateOf(UserRepository.getAll().toList())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(text = "Usuarios")

        Button(
            onClick = {
                navController.navigate(Routes.ADD_USER)
            }
        ) {
            Text("Agregar")
        }

        LazyColumn {

            items(users) { user ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(5.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(10.dp)
                    ) {

                        Text(text = "ID: ${user.id}")
                        Text(text = "Usuario: ${user.username}")

                        Button(
                            onClick = {
                                UserRepository.delete(user.id)
                                users = UserRepository.getAll().toList()
                            }
                        ) {
                            Text("Eliminar")
                        }
                    }
                }
            }
        }

        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text("Volver")
        }
    }
}