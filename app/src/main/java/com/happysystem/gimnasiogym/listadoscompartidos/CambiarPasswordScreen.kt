package com.happysystem.gimnasiogym.listadoscompartidos

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.database.FirebaseDatabase
import com.happysystem.gimnasiogym.administrador.Usuario

@Composable
fun CambiarPasswordScreen(id: String, navController: NavController) {
    val context = LocalContext.current
    var passwordActual by remember { mutableStateOf("") }
    var nuevaPassword by remember { mutableStateOf("") }
    var confirmarPassword by remember { mutableStateOf("") }
    var cargando by remember { mutableStateOf(false) }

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
                    .padding(vertical = 12.dp, horizontal = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Cambiar Contraseña de Usuario",
                    fontSize = 22.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Campo Password Actual
            OutlinedTextField(
                value = passwordActual,
                onValueChange = { passwordActual = it },
                placeholder = { Text("Contraseña Actual") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(backgroundColor = Color.White)
            )

            // Campo Nueva Password
            OutlinedTextField(
                value = nuevaPassword,
                onValueChange = { nuevaPassword = it },
                placeholder = { Text("Nueva Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(backgroundColor = Color.White)
            )

            // Confirmar Nueva Password
            OutlinedTextField(
                value = confirmarPassword,
                onValueChange = { confirmarPassword = it },
                placeholder = { Text("Confirmar Nueva Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(backgroundColor = Color.White)
            )

            if (cargando) {
                CircularProgressIndicator(modifier = Modifier.padding(top = 16.dp), color = Color(0xFFEAA94A))
            } else {
                Button(
                    onClick = {
                        if (passwordActual.isEmpty() || nuevaPassword.isEmpty() || confirmarPassword.isEmpty()) {
                            Toast.makeText(context, "Llena todos los campos", Toast.LENGTH_SHORT).show()
                        } else if (nuevaPassword != confirmarPassword) {
                            Toast.makeText(context, "Las nuevas contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                        } else {
                            cargando = true
                            database.child(id).get().addOnSuccessListener { snapshot ->
                                val usuario = snapshot.getValue(Usuario::class.java)
                                if (usuario != null && usuario.password == passwordActual) {
                                    // Actualizar contraseña
                                    database.child(id).child("password").setValue(nuevaPassword)
                                        .addOnSuccessListener {
                                            cargando = false
                                            Toast.makeText(context, "Contraseña actualizada", Toast.LENGTH_SHORT).show()
                                            navController.popBackStack()
                                        }
                                } else {
                                    cargando = false
                                    Toast.makeText(context, "Contraseña actual incorrecta", Toast.LENGTH_SHORT).show()
                                }
                            }.addOnFailureListener {
                                cargando = false
                                Toast.makeText(context, "Error de conexión", Toast.LENGTH_SHORT).show()
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                    colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF266FC7), contentColor = Color.White),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Actualizar")
                }

                Button(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFFF56B62), contentColor = Color.White),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Cancelar")
                }
            }
        }
    }
}
