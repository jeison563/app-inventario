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
import com.example.inventario.repository.ProductRepository

@Composable
fun ProductsScreen(navController: NavController) {

    var products by remember {
        mutableStateOf(ProductRepository.getAll().toList())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(text = "Productos")

        Button(
            onClick = {
                navController.navigate(Routes.ADD_PRODUCT)
            }
        ) {
            Text("Agregar")
        }

        LazyColumn {

            items(products) { product ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(5.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(10.dp)
                    ) {

                        Text(text = product.name)
                        Text(text = "Precio: ${product.price}")
                        Text(text = "Stock: ${product.stock}")

                        Button(
                            onClick = {
                                ProductRepository.delete(product.id)
                                products = ProductRepository.getAll().toList()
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