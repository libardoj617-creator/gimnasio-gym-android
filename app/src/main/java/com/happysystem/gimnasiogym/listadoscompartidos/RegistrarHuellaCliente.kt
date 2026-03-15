package com.happysystem.gimnasiogym.listadoscompartidos

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import com.happysystem.gimnasiogym.R

@Composable
fun RegistrarHuellaCliente(clienteNombre: String, navController: NavHostController) {
    var registrado by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Registro de Huella",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Mostrar nombre del cliente
        Text(text = "Cliente: $clienteNombre", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(40.dp))

        // Ícono de huella digital
        Image(
            painter = painterResource(id = R.drawable.imagenhuella),
            contentDescription = "Huella digital",
            modifier = Modifier.size(100.dp) // Ajusta el tamaño si quieres
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { registrado = true },
            colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF1E88E5)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar Huella", color = Color.White)
        }

        if (registrado) {
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "✅ La huella de $clienteNombre ha sido registrada correctamente",
                color = Color(0xFF2E7D32),
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "La huella de $clienteNombre está habilitada para ingresar al gimnasio",
                color = Color(0xFF2E7D32),
                fontWeight = FontWeight.Bold
            )
        }
    }
}
/*@Composable
fun RegistrarHuellaCliente(clienteNombre: String, clienteIdEncriptado: String) {
    var registrado by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Registro de Huella",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Datos simulados del cliente
        Text(text = "Cliente: $clienteNombre", fontSize = 18.sp)
        Text(text = "ID (encriptado): $clienteIdEncriptado", fontSize = 14.sp, color = Color.Gray)

        Spacer(modifier = Modifier.height(40.dp))

        // Ícono de huella digital (usa un drawable en res/drawable)
        Image(
            painter = painterResource(id = R.drawable.imagenhuella),
            contentDescription = "Huella digital",
            modifier = Modifier.size(10.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { registrado = true },
            colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF1E88E5)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar Huella", color = Color.White)
        }

        if (registrado) {
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "✅ Huella habilitada para ingresar al gimnasio",
                color = Color(0xFF2E7D32),
                fontWeight = FontWeight.Bold
            )
        }
    }
}*/
