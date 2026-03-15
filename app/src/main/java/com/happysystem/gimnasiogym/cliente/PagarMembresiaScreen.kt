package com.happysystem.gimnasiogym.cliente

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.happysystem.gimnasiogym.R

@Composable
fun PagarMembresiaScreen(nombre: String, navController: NavController) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFDCDCDC) // Fondo gris
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
                .border(2.dp, Color(0xFF343333), RoundedCornerShape(12.dp))
                .background(Color(0xFFA9A8A0), RoundedCornerShape(15.dp))
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Cabecera
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFEAA94A), RoundedCornerShape(16.dp))
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("GYM", fontSize = 34.sp, color = Color.Black)
                    Text("Pago de Membresía", fontSize = 18.sp, color = Color.Black)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Nombre del cliente
            Text(
                text = "Cliente: $nombre",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Opciones de membresía
            Text("Selecciona la duración de la membresía:", fontSize = 18.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))

            val membresias = listOf("1 Año", "1 Mes", "1 Semana", "1 Día")

            membresias.forEach { duracion ->
                Button(
                    onClick = { /* Acción de selección */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF538FE8),
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(duracion, fontSize = 18.sp)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Métodos de pago
            Text("Selecciona el método de pago:", fontSize = 18.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))

            // Pago Bancolombia
            Button(
                onClick = { /* Acción Bancolombia */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFFFCFDFC),
                    contentColor = Color(0xFF161617)
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logo_bancolombia),
                        contentDescription = "Bancolombia",
                        modifier = Modifier.size(30.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Pagar con Bancolombia", fontSize = 20.sp)
                }
            }

            // Pago Nequi
            Button(
                onClick = { /* Acción Nequi */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color(0xFF2B2A2D),
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logo_nequi),
                        contentDescription = "Nequi",
                        modifier = Modifier.size(30.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Pagar con Nequi", fontSize = 20.sp)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Botón volver
            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth(),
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