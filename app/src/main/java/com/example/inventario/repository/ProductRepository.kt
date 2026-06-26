package com.example.inventario.repository

import com.example.inventario.model.Product

object ProductRepository {

    private val products = mutableListOf<Product>()
    private var idCounter = 1

    fun getAll() = products

    fun add(name: String, price: String, stock: String): Result<Unit> {
        return try {

            if (name.isBlank() || price.isBlank() || stock.isBlank())
                return Result.failure(Exception("Campos vacíos"))

            val p = price.toDoubleOrNull()
                ?: return Result.failure(Exception("Precio inválido"))

            val s = stock.toIntOrNull()
                ?: return Result.failure(Exception("Stock inválido"))

            products.add(Product(idCounter++, name, p, s))

            Result.success(Unit)

        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun delete(id: Int): Result<Unit> {
        return try {
            val removed = products.removeIf { it.id == id }

            if (!removed)
                return Result.failure(Exception("Producto no encontrado"))

            Result.success(Unit)

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}