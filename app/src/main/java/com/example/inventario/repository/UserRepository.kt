package com.example.inventario.repository

import com.example.inventario.model.User

object UserRepository {

    private val users = mutableListOf(
        User(1, "admin", "1234")
    )

    private var idCounter = 2

    fun login(username: String, password: String): Result<Unit> {
        return try {
            val user = users.find { it.username == username && it.password == password }

            if (user != null) Result.success(Unit)
            else Result.failure(Exception("Credenciales incorrectas"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun register(username: String, password: String): Result<Unit> {
        return try {

            if (username.isBlank() || password.isBlank())
                return Result.failure(Exception("Campos vacíos"))

            if (users.any { it.username == username })
                return Result.failure(Exception("Usuario ya existe"))

            users.add(User(idCounter++, username, password))

            Result.success(Unit)

        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getAll() = users

    fun delete(id: Int): Result<Unit> {
        return try {
            val removed = users.removeIf { it.id == id }

            if (!removed)
                return Result.failure(Exception("Usuario no encontrado"))

            Result.success(Unit)

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}