package com.happysystem.gimnasiogym.cliente

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun ClienteScreen(nombre: String, navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFDCDCDC)), // Fondo gris de toda la pantalla
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .width(350.dp)
                .border(
                    width = 2.dp,
                    color = Color(0xFF343333),
                    shape = RoundedCornerShape(12.dp)
                )
                .background(Color(0xFFA9A8A0), RoundedCornerShape(15.dp))
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Cabecera naranja
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color(0xFFEAA94A),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("GYM", fontSize = 34.sp, color = Color.Black)
                    Text("Bienvenid@ $nombre", fontSize = 18.sp, color = Color.Black)
                }
            }

            Text(
                "Cliente",
                fontSize = 18.sp,
                color = Color.Black,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(vertical = 10.dp)
            )

            // Contenedor gris claro para las opciones del cliente
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.LightGray, RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    // Estado de membresía
                    Text(
                        "Membresía activa hasta: 30/09/2025",
                        fontSize = 16.sp,
                        color = Color.Black,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    // Botón para pagar membresía
                    Button(
                        onClick = { navController.navigate("pagar_membresia/$nombre") },
                        //onClick recibe la direccion para pagar membresia
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color(0xFF538FE8),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Pagar Membresía", fontSize = 16.sp)
                    }

                    // Alerta de usuarios entrenando
                    Text(
                        "Actualmente entrenan 27 usuarios",
                        fontSize = 16.sp,
                        color = Color.Black,
                        modifier = Modifier.padding(top = 16.dp)
                    )

                    // Botón salir
                    Button(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color(0xFFF56B62),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Salir", fontSize = 16.sp)
                    }
                }
            }
        }
    }
}