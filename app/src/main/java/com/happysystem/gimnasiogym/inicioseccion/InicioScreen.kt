package com.happysystem.gimnasiogym.inicioseccion

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.database.FirebaseDatabase
import com.happysystem.gimnasiogym.administrador.Usuario

@Composable
fun InicioScreen(navController: NavController) {
    val context = LocalContext.current
    var idUsuario by remember { mutableStateOf("") }
    var contraseña by remember { mutableStateOf("") }
    var cargando by remember { mutableStateOf(false) }

    // Referencia a la base de datos de usuarios
    val database = FirebaseDatabase.getInstance("https://gimnasiogym-89e97-default-rtdb.firebaseio.com/").getReference("usuarios")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFD6D1CC)), // Fondo
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .width(350.dp)
                .border(
                    width = 2.dp, // Grosor de la línea negra
                    color = Color(0xFF343333), // Color negro
                    shape = RoundedCornerShape(12.dp) // Esquinas redondeadas
                )
                .background(Color(0xFFEAA94A), RoundedCornerShape(10.dp)) // Contenedor naranja
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "GYM",
                fontSize = 62.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF333333)
            )
            Text(
                text = "Gimnasio",
                fontSize = 20.sp,
                color = Color(0xFF222222),
                modifier = Modifier.padding(bottom = 20.dp)
            )
            Text(
                text = "Inicio de Sesión",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF333333),
                modifier = Modifier.padding(bottom = 20.dp)
            )

            OutlinedTextField(
                value = idUsuario,
                onValueChange = { idUsuario = it },
                placeholder = { Text("ID / Identificación") },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFFFFFFF),
                    unfocusedContainerColor = Color(0xFFD5D4D4)
                )
            )

            OutlinedTextField(
                value = contraseña,
                onValueChange = { contraseña = it },
                placeholder = { Text("Contraseña") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .padding(top = 8.dp),
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                shape = RoundedCornerShape(16.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFFFFFFF),
                    unfocusedContainerColor = Color(0xFFD5D4D4)
                )
            )

            if (cargando) {
                CircularProgressIndicator(modifier = Modifier.padding(top = 16.dp), color = Color.White)
            } else {
                Button(
                    onClick = {
                        if (idUsuario.isNotEmpty() && contraseña.isNotEmpty()) {
                            cargando = true
                            database.child(idUsuario).get().addOnSuccessListener { snapshot ->
                                cargando = false
                                val usuario = snapshot.getValue(Usuario::class.java)

                                if (usuario != null && usuario.password == contraseña) {
                                    val cargoLower = usuario.cargo.lowercase().trim()
                                    
                                    // Búsqueda flexible que acepta masculino y femenino
                                    val destino = when {
                                        cargoLower.contains("admin") -> "administrador/${usuario.cedula}"
                                        cargoLower.contains("entrena") -> "entrenador/${usuario.cedula}"
                                        else -> "cliente/${usuario.cedula}"
                                    }
                                    navController.navigate(destino)
                                } else {
                                    Toast.makeText(context, "ID o Contraseña incorrectos", Toast.LENGTH_SHORT).show()
                                }
                            }.addOnFailureListener {
                                cargando = false
                                Toast.makeText(context, "Error de conexión", Toast.LENGTH_SHORT).show()
                            }
                        } else {
                            Toast.makeText(context, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2196F3),
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(text = "Iniciar", fontSize = 25.sp)
                }
            }
        }
    }
}
