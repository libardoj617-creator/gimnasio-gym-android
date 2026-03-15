package com.happysystem.gimnasiogym

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.happysystem.gimnasiogym.administrador.AdministradorScreen
import com.happysystem.gimnasiogym.administrador.RegistrarNuevoUsuario
import com.happysystem.gimnasiogym.cliente.ClienteScreen
import com.happysystem.gimnasiogym.cliente.PagarMembresiaScreen
import com.happysystem.gimnasiogym.entrenador.EntrenadorScreen
import com.happysystem.gimnasiogym.inicioseccion.InicioScreen
import com.happysystem.gimnasiogym.listadoscompartidos.CambiarPasswordScreen
import com.happysystem.gimnasiogym.listadoscompartidos.ClientesActivosScreen
import com.happysystem.gimnasiogym.listadoscompartidos.EditarNombreClienteScreen
import com.happysystem.gimnasiogym.listadoscompartidos.EditarNombreScreen
import com.happysystem.gimnasiogym.listadoscompartidos.ListaClientesGeneral
import com.happysystem.gimnasiogym.listadoscompartidos.RegistrarHuellaCliente
import com.happysystem.gimnasiogym.listadoscompartidos.RegistrarNuevoCliente

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Surface(color = MaterialTheme.colors.background) {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "inicio") {
                    composable("inicio") {
                        InicioScreen(navController)
                    }

                    composable("administrador/{id}") { backStackEntry ->
                        val id = backStackEntry.arguments?.getString("id") ?: ""
                        AdministradorScreen(id, navController)
                    }

                    composable("entrenador/{id}") { backStackEntry ->
                        val id = backStackEntry.arguments?.getString("id") ?: ""
                        EntrenadorScreen(id, navController)
                    }

                    composable("cambiar_password/{id}") { backStackEntry ->
                        val id = backStackEntry.arguments?.getString("id") ?: ""
                        CambiarPasswordScreen(id, navController)
                    }

                    composable("editar_nombre") {
                        EditarNombreScreen(navController)
                    }

                    composable("editar_nombre_cliente") {
                        EditarNombreClienteScreen(navController)
                    }
                    
                    composable("ListaClientesGeneral") {
                        ListaClientesGeneral(navController)
                    }

                    // Nueva pantalla: Clientes Activos
                    composable("ClientesActivos") {
                        ClientesActivosScreen(navController)
                    }

                    composable("listadoscompartidos/{nombre}") { backStackEntry ->
                        val nombre = backStackEntry.arguments?.getString("nombre") ?: "listadoscompartidos"
                        RegistrarHuellaCliente(clienteNombre = nombre, navController = navController)
                    }

                    composable("cliente/{nombre}") { backStackEntry ->
                        val nombre = backStackEntry.arguments?.getString("nombre")
                        ClienteScreen(nombre ?: "Cliente", navController)
                    }

                    composable("pagar_membresia/{nombre}") { backStackEntry ->
                        val nombre = backStackEntry.arguments?.getString("nombre")
                        PagarMembresiaScreen(nombre ?: "Cliente", navController)
                    }

                    composable("RegistrarNuevoCliente") {
                        RegistrarNuevoCliente(navController = navController)
                    }

                    composable("RegistrarNuevoUsuario") {
                        RegistrarNuevoUsuario(navController = navController)
                    }
                }
            }
        }
    }
}
