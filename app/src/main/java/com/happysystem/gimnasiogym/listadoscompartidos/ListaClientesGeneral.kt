package com.happysystem.gimnasiogym.listadoscompartidos

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

@Composable
fun ListaClientesGeneral(navController: NavController) {
    var listaClientes by remember { mutableStateOf(listOf<Cliente>()) }
    var cargando by remember { mutableStateOf(true) }

    // Consultar clientes en Firebase
    LaunchedEffect(Unit) {
        val database = FirebaseDatabase.getInstance("https://gimnasiogym-89e97-default-rtdb.firebaseio.com/").getReference("clientes")
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val clientes = mutableListOf<Cliente>()
                for (item in snapshot.children) {
                    val cliente = item.getValue(Cliente::class.java)
                    if (cliente != null) {
                        clientes.add(cliente)
                    }
                }
                listaClientes = clientes
                cargando = false
            }

            override fun onCancelled(error: DatabaseError) {
                cargando = false
            }
        })
    }

    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFFDCDCDC)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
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
                Text("Lista General de Clientes", fontSize = 22.sp, color = Color.Black, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (cargando) {
                CircularProgressIndicator(color = Color(0xFFEAA94A))
            } else {
                if (listaClientes.isEmpty()) {
                    Text("No hay clientes registrados aún.", color = Color.Gray)
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(listaClientes) { cliente ->
                            ItemCliente(cliente)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFFF56B62), contentColor = Color.White),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Volver al Panel")
            }
        }
    }
}

@Composable
fun ItemCliente(cliente: Cliente) {
    Card(
        modifier = Modifier.fillMaxWidth().border(1.dp, Color.Gray, RoundedCornerShape(12.dp)),
        elevation = 4.dp,
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = cliente.nombre, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                Text(text = "Cédula: ${cliente.cedula}", fontSize = 14.sp, color = Color.DarkGray)
                Text(text = "Tel: ${cliente.telefono}", fontSize = 14.sp, color = Color.DarkGray)
            }
            
            // Etiqueta de Estado
            Box(
                modifier = Modifier
                    .background(
                        if (cliente.estado == "Activo") Color(0xFF4CAF50) else Color(0xFFF44336),
                        RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(text = cliente.estado, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
