package com.happysystem.gimnasiogym.entrenador

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.database.FirebaseDatabase
import com.happysystem.gimnasiogym.administrador.Usuario

@Composable
fun EntrenadorScreen(id: String, navController: NavController) {
    var nombreUsuario by remember { mutableStateOf("Cargando...") }
    var cargoUsuario by remember { mutableStateOf("Entrenador") }
    var cargando by remember { mutableStateOf(true) }

    // Buscar los datos en Firebase usando el ID (Cédula)
    LaunchedEffect(id) {
        val database = FirebaseDatabase.getInstance("https://gimnasiogym-89e97-default-rtdb.firebaseio.com/").getReference("usuarios")
        database.child(id).get().addOnSuccessListener { snapshot ->
            val usuario = snapshot.getValue(Usuario::class.java)
            if (usuario != null) {
                // Tomamos el primer nombre y el cargo tal cual está en Firebase
                nombreUsuario = usuario.nombre.split(" ").firstOrNull() ?: usuario.nombre
                cargoUsuario = usuario.cargo
            }
            cargando = false
        }.addOnFailureListener {
            nombreUsuario = "Error"
            cargando = false
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFDCDCDC)), // Fondo gris de toda la pantalla
        contentAlignment = Alignment.Center
    ) {
        if (cargando) {
            CircularProgressIndicator(color = Color(0xFFEAA94A))
        } else {
            Column(
                modifier = Modifier
                    .width(350.dp)
                    .border(
                        width = 2.dp, // Grosor de la línea negra
                        color = Color(0xFF343333), // Color negro
                        shape = RoundedCornerShape(12.dp) // Esquinas redondeadas
                    )
                    .background(Color(0xFFA9A8A0), RoundedCornerShape(15.dp)) // Fondo naranja principal
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(       // Cabecera en naranja
                    modifier = Modifier
                        .fillMaxWidth()            // ocupa todo el ancho
                        .background(
                            color = Color(0xFFEAA94A),           // naranja
                            shape = RoundedCornerShape(16.dp)    // bordes redondeados
                        )
                        .padding(vertical = 12.dp), // espacio interno
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("GYM", fontSize = 34.sp, color = Color.Black)
                        // Muestra el cargo real de Firebase (ej: Entrenadora)
                        Text("$cargoUsuario: $nombreUsuario", fontSize = 18.sp, color = Color.Black)
                    }
                }
                Text(
                    "Panel de Entrenamiento",
                    fontSize = 18.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(vertical = 10.dp)//asi separa el texto arriba y abajo
                )

                // Contenedor gris con borde naranja para botones
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.LightGray, RoundedCornerShape(12.dp)) // Fondo gris claro
                        .padding(12.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        val botones = listOf(
                            "Clientes activos" to Color(0xFF538FE8),
                            "Clientes inactivos" to Color(0xFFF56B62),
                            "Lista de ingreso clientes" to Color(0xFF538FE8),
                            "Lista de clientes general" to Color(0xFF538FE8),
                            "Informe diario" to Color(0xFF538FE8),
                            "Registrar nuevo cliente" to Color(0xFF266FC7),
                            "Cambiar contraseña" to Color(0xFFEAA94A) 
                        )

                        botones.forEach { (texto, color) ->
                            BotonEntrenador(texto, color) {
                                when (texto) {
                                    "Clientes activos" -> navController.navigate("ClientesActivos")
                                    "Registrar nuevo cliente" -> navController.navigate("RegistrarNuevoCliente")
                                    "Lista de clientes general" -> navController.navigate("ListaClientesGeneral")
                                    "Cambiar contraseña" -> navController.navigate("cambiar_password/$id")
                                }
                            }
                        }

                        // Botón salir también dentro del contenedor gris
                        Button(
                            onClick = { navController.popBackStack() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp),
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
}

@Composable
fun BotonEntrenador(texto: String, color: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = ButtonDefaults.buttonColors(
            backgroundColor = color,
            contentColor = Color.Black
        ),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(text = texto, fontSize = 16.sp)
    }
}
