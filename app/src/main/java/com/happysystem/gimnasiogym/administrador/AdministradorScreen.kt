package com.happysystem.gimnasiogym.administrador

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

@Composable
fun AdministradorScreen(id: String, navController: NavController) {
    var nombreUsuario by remember { mutableStateOf("Cargando...") }
    var cargoUsuario by remember { mutableStateOf("Administrador") }
    var cargando by remember { mutableStateOf(true) }

    LaunchedEffect(id) {
        val database = FirebaseDatabase.getInstance("https://gimnasiogym-89e97-default-rtdb.firebaseio.com/").getReference("usuarios")
        database.child(id).get().addOnSuccessListener { snapshot ->
            val usuario = snapshot.getValue(Usuario::class.java)
            if (usuario != null) {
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
        modifier = Modifier.fillMaxSize().background(Color(0xFFDCDCDC)),
        contentAlignment = Alignment.Center
    ) {
        if (cargando) {
            CircularProgressIndicator(color = Color(0xFFEAA94A))
        } else {
            Column(
                modifier = Modifier
                    .width(350.dp)
                    .border(2.dp, Color(0xFF343333), RoundedCornerShape(12.dp))
                    .background(Color(0xFFA9A8A0), RoundedCornerShape(15.dp))
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFEAA94A), RoundedCornerShape(16.dp))
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("GYM", fontSize = 34.sp, color = Color.Black)
                        Text("$cargoUsuario: $nombreUsuario", fontSize = 18.sp, color = Color.Black)
                    }
                }
                
                Text("Bienvenid@ $nombreUsuario", fontSize = 18.sp, color = Color.Black, fontWeight = FontWeight.Medium, modifier = Modifier.padding(vertical = 10.dp))

                Box(
                    modifier = Modifier.fillMaxWidth().background(Color.LightGray, RoundedCornerShape(12.dp)).padding(12.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        val botones = listOf(
                            "Clientes activos" to Color(0xFF538FE8),
                            "Clientes inactivos" to Color(0xFFF56B62),
                            "Lista de ingreso clientes" to Color(0xFF538FE8),
                            "Lista de clientes general" to Color(0xFF538FE8),
                            "Informe diario" to Color(0xFF538FE8),
                            "Registrar nuevo usuario" to Color(0xFF266FC7),
                            "Registrar nuevo cliente" to Color(0xFF266FC7),
                            "Editar cliente" to Color(0xFF538FE8),
                            "Cambiar contraseña" to Color(0xFFEAA94A)
                        )

                        botones.forEach { (texto, color) ->
                            BotonAdministrador(texto, color) {
                                when (texto) {
                                    "Clientes activos" -> navController.navigate("ClientesActivos")
                                    "Registrar nuevo cliente" -> navController.navigate("RegistrarNuevoCliente")
                                    "Registrar nuevo usuario" -> navController.navigate("RegistrarNuevoUsuario")
                                    "Cambiar contraseña" -> navController.navigate("cambiar_password/$id")
                                    "Lista de clientes general" -> navController.navigate("ListaClientesGeneral")
                                    "Editar cliente" -> navController.navigate("editar_nombre_cliente")
                                }
                            }
                        }

                        Button(
                            onClick = { navController.popBackStack() },
                            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                            colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFFF56B62), contentColor = Color.White),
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
fun BotonAdministrador(texto: String, color: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        colors = ButtonDefaults.buttonColors(backgroundColor = color, contentColor = Color.Black),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(text = texto, fontSize = 16.sp)
    }
}
