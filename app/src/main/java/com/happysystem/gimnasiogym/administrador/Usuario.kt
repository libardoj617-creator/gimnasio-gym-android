package com.happysystem.gimnasiogym.administrador

data class Usuario(
    val id: String = "",
    val nombre: String = "",
    val cedula: String = "",
    val telefono: String = "",
    val cargo: String = "", // Administrador, Entrenador
    val password: String = ""
)
