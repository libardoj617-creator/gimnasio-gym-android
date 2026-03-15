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
fun ClientesActivosScreen(navController: NavController) {
    var listaActivos by remember { mutableStateOf(listOf<Cliente>()) }
    var cargando by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        val database = FirebaseDatabase.getInstance("https://gimnasiogym-89e97-default-rtdb.firebaseio.com/").getReference("clientes")
        // Filtrar directamente en la consulta de Firebase por estado "Activo"
        database.orderByChild("estado").equalTo("Activo")
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    val activos = mutableListOf<Cliente>()
                    for (item in snapshot.children) {
                        val cliente = item.getValue(Cliente::class.java)
                        if (cliente != null) {
                            activos.add(cliente)
                        }
                    }
                    listaActivos = activos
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
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF4CAF50), RoundedCornerShape(16.dp)) // Verde para Activos
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Clientes Activos", fontSize = 22.sp, color = Color.White, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (cargando) {
                CircularProgressIndicator(color = Color(0xFF4CAF50))
            } else {
                if (listaActivos.isEmpty()) {
                    Text("No hay clientes activos en este momento.", color = Color.Gray)
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(listaActivos) { cliente ->
                            ItemCliente(cliente) // Reutilizamos el componente ItemCliente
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
                Text("Volver")
            }
        }
    }
}
