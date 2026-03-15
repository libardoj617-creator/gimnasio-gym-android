package com.happysystem.gimnasiogym.listadoscompartidos

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.database.FirebaseDatabase
import com.happysystem.gimnasiogym.administrador.Usuario

@Composable
fun EditarNombreScreen(navController: NavController) {
    val context = LocalContext.current
    var idBusqueda by remember { mutableStateOf("") }
    var nombreEncontrado by remember { mutableStateOf("") }
    var nuevoNombre by remember { mutableStateOf("") }
    var buscando by remember { mutableStateOf(false) }
    var actualizando by remember { mutableStateOf(false) }
    var usuarioEncontrado by remember { mutableStateOf(false) }

    val database = FirebaseDatabase.getInstance("https://gimnasiogym-89e97-default-rtdb.firebaseio.com/").getReference("usuarios")

    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFFDCDCDC)),
        contentAlignment = Alignment.Center
    ) {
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
                Text("Corregir Nombre (Por ID)", fontSize = 20.sp, color = Color.Black, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 1. Campo de ID
            OutlinedTextField(
                value = idBusqueda,
                onValueChange = { 
                    idBusqueda = it
                    usuarioEncontrado = false 
                    nombreEncontrado = ""
                },
                label = { Text("Cédula / ID del Usuario") },
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(backgroundColor = Color.White)
            )

            // Botón Buscar
            Button(
                onClick = {
                    if (idBusqueda.isEmpty()) {
                        Toast.makeText(context, "Ingresa un ID", Toast.LENGTH_SHORT).show()
                    } else {
                        buscando = true
                        database.child(idBusqueda).get().addOnSuccessListener { snapshot ->
                            buscando = false
                            val usuario = snapshot.getValue(Usuario::class.java)
                            if (usuario != null) {
                                nombreEncontrado = usuario.nombre
                                usuarioEncontrado = true
                            } else {
                                Toast.makeText(context, "Usuario no encontrado", Toast.LENGTH_SHORT).show()
                                usuarioEncontrado = false
                            }
                        }.addOnFailureListener {
                            buscando = false
                            Toast.makeText(context, "Error de conexión", Toast.LENGTH_SHORT).show()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF538FE8), contentColor = Color.White),
                shape = RoundedCornerShape(8.dp)
            ) {
                if (buscando) CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White)
                else Text("Consultar ID")
            }

            if (usuarioEncontrado) {
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "Nombre actual: $nombreEncontrado",
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF333333)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // 2. Campo Nuevo Nombre
                OutlinedTextField(
                    value = nuevoNombre,
                    onValueChange = { nuevoNombre = it },
                    label = { Text("Escribe el nombre correcto") },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.outlinedTextFieldColors(backgroundColor = Color.White)
                )

                // Botón Actualizar
                Button(
                    onClick = {
                        if (nuevoNombre.trim().isEmpty()) {
                            Toast.makeText(context, "Escribe el nuevo nombre", Toast.LENGTH_SHORT).show()
                        } else {
                            actualizando = true
                            database.child(idBusqueda).child("nombre").setValue(nuevoNombre.trim())
                                .addOnSuccessListener {
                                    actualizando = false
                                    Toast.makeText(context, "¡Nombre corregido!", Toast.LENGTH_SHORT).show()
                                    navController.popBackStack()
                                }
                                .addOnFailureListener {
                                    actualizando = false
                                    Toast.makeText(context, "Error al actualizar", Toast.LENGTH_SHORT).show()
                                }
                        }
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                    colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF266FC7), contentColor = Color.White),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    if (actualizando) CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White)
                    else Text("Guardar Cambios")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFFF56B62), contentColor = Color.White),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Cancelar / Volver")
            }
        }
    }
}
