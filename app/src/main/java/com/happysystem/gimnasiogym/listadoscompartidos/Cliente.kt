package com.happysystem.gimnasiogym.listadoscompartidos

data class Cliente(
    val id: String = "",
    val nombre: String = "",
    val cedula: String = "",
    val telefono: String = "",
    val fechaIngreso: Long = System.currentTimeMillis(),
    val estado: String = "Activo", // Activo o Inactivo
    val observaciones: String = ""
)
