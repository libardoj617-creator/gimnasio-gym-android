package com.happysystem.gimnasiogym.listadoscompartidos

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.database.FirebaseDatabase

@Composable
fun RegistrarNuevoCliente(navController: NavController) {
    val context = LocalContext.current
    val database = FirebaseDatabase.getInstance("https://gimnasiogym-89e97-default-rtdb.firebaseio.com/").getReference("clientes")

    var nombre by remember { mutableStateOf("") }
    var cedula by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var observaciones by remember { mutableStateOf("") }
    var cargando by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFDCDCDC)), 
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
                    Text("Bienvenid@ Administrador", fontSize = 18.sp, color = Color.Black)
                }
            }

            Text(
                "Datos del Nuevo Cliente",
                fontSize = 18.sp,
                color = Color.Black,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(vertical = 10.dp)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.LightGray, RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    CustomTextField(value = nombre, onValueChange = { nombre = it }, label = "Nombre Completo")
                    CustomTextField(value = cedula, onValueChange = { cedula = it }, label = "Cédula / Identificación")
                    CustomTextField(value = telefono, onValueChange = { telefono = it }, label = "Teléfono de contacto")
                    CustomTextField(value = observaciones, onValueChange = { observaciones = it }, label = "Observaciones (opcional)")

                    if (cargando) {
                        CircularProgressIndicator(modifier = Modifier.padding(top = 16.dp), color = Color(0xFF266FC7))
                    } else {
                        Button(
                            onClick = {
                                val cedulaLimpia = cedula.trim()
                                if (nombre.isNotEmpty() && cedulaLimpia.isNotEmpty()) {
                                    cargando = true
                                    // MEJORA: Verificar si el ID ya existe antes de guardar
                                    database.child(cedulaLimpia).get().addOnSuccessListener { snapshot ->
                                        if (snapshot.exists()) {
                                            cargando = false
                                            Toast.makeText(context, "Error: La cédula $cedulaLimpia ya está registrada", Toast.LENGTH_LONG).show()
                                        } else {
                                            val nuevoCliente = Cliente(
                                                id = cedulaLimpia,
                                                nombre = nombre.trim(),
                                                cedula = cedulaLimpia,
                                                telefono = telefono.trim(),
                                                observaciones = observaciones.trim()
                                            )

                                            database.child(cedulaLimpia).setValue(nuevoCliente)
                                                .addOnSuccessListener {
                                                    cargando = false
                                                    Toast.makeText(context, "Cliente guardado con éxito", Toast.LENGTH_SHORT).show()
                                                    navController.popBackStack()
                                                }
                                                .addOnFailureListener { e ->
                                                    cargando = false
                                                    Toast.makeText(context, "Error al guardar: ${e.message}", Toast.LENGTH_LONG).show()
                                                }
                                        }
                                    }.addOnFailureListener {
                                        cargando = false
                                        Toast.makeText(context, "Error de conexión", Toast.LENGTH_SHORT).show()
                                    }
                                } else {
                                    Toast.makeText(context, "Nombre y Cédula son obligatorios", Toast.LENGTH_SHORT).show()
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 16.dp),
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = Color(0xFF266FC7),
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("Guardar Cliente", fontSize = 16.sp)
                        }
                    }

                    Button(
                        onClick = { /* Lógica de huella */ },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color(0xFF4455EF),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Registrar Huella", fontSize = 16.sp)
                    }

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
                        Text("Volver", fontSize = 16.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun CustomTextField(value: String, onValueChange: (String) -> Unit, label: String) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(label) },
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(vertical = 4.dp),
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        colors = TextFieldDefaults.outlinedTextFieldColors(
            focusedBorderColor = Color(0xFF538FE8),
            unfocusedBorderColor = Color.Gray,
            backgroundColor = Color.White,
            cursorColor = Color(0xFF538FE8)
        )
    )
}
