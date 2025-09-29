<<<<<<< HEAD
package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.TemperatureActivity
import com.example.myapplication.ui.theme.MyApplicationTheme
import kotlinx.coroutines.launch

// rutas para identificar cada pantalla
private object Routes {
    const val HOME = "home"
    const val REGISTER = "register"
    const val CATALOG = "catalog"
    const val DISPATCH = "dispatch"
    const val TEMP = "temperature"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()
                DrawerScaffold(navController)
=======
@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Login
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.DistanceActivity
import com.example.myapplication.ui.MenuActivity
import com.example.myapplication.ui.RegisterActivity
import com.example.myapplication.ui.TemperatureActivity
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val auth by lazy { FirebaseAuth.getInstance() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val user = auth.currentUser
        val displayName = user?.displayName ?: "Usuario"
        val email = user?.email ?: ""

        setContent {
            MaterialTheme {
                MainScaffold(
                    displayName = displayName,
                    email = email,
                    onOpenGuardarUbicacion = {
                        startActivity(Intent(this, GuardarUbicacionActivity::class.java))
                    },
                    onOpenDistance = {
                        startActivity(Intent(this, DistanceActivity::class.java))
                    },
                    onOpenTemperature = {
                        startActivity(Intent(this, TemperatureActivity::class.java))
                    },
                    onOpenCatalog = {
                        startActivity(Intent(this, CatalogActivity::class.java))
                    },
                    onOpenDispatch = {
                        startActivity(Intent(this, DispatchActivity::class.java))
                    },

                    onOpenLogin = {
                        startActivity(Intent(this, LoginActivity::class.java))
                    },
                    onOpenRegister = {
                        startActivity(Intent(this, RegisterActivity::class.java))
                    },
                    onOpenLegacyMenu = {
                        startActivity(Intent(this, MenuActivity::class.java))
                    },
                    onSignOut = {
                        auth.signOut()
                        Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show()
                        // startActivity(Intent(this, LoginActivity::class.java))
                        // finish()
                    }
                )
>>>>>>> 2679e68 (primera subida)
            }
        }
    }
}

<<<<<<< HEAD
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrawerScaffold(navController: NavHostController) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val backStack by navController.currentBackStackEntryAsState()
    val currentRoute = backStack?.destination?.route

    val items = listOf(
        "Inicio" to Routes.HOME,
        "Registro" to Routes.REGISTER,
        "Catálogo" to Routes.CATALOG,
        "Despacho" to Routes.DISPATCH,
        "Temperatura" to Routes.TEMP
    )
=======
@Composable
private fun MainScaffold(
    displayName: String,
    email: String,
    onOpenGuardarUbicacion: () -> Unit,
    onOpenDistance: () -> Unit,
    onOpenTemperature: () -> Unit,
    onOpenCatalog: () -> Unit,
    onOpenDispatch: () -> Unit,
    onOpenLogin: () -> Unit,
    onOpenRegister: () -> Unit,
    onOpenLegacyMenu: () -> Unit,
    onSignOut: () -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
>>>>>>> 2679e68 (primera subida)

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
<<<<<<< HEAD
                Text(
                    "Menú",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(16.dp)
                )
                items.forEach { (title, route) ->
                    NavigationDrawerItem(
                        label = { Text(title) },
                        selected = currentRoute == route,
                        onClick = {
                            navController.navigate(route) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                            scope.launch { drawerState.close() }
                        },
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
=======
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "Menú",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )

                // ---- SECCIÓN FUNCIONALIDADES ----
                NavigationDrawerItem(
                    label = { Text("Guardar ubicación") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close() }; onOpenGuardarUbicacion() },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text("Calcular distancia") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close() }; onOpenDistance() },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text("Controlar temperatura") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close() }; onOpenTemperature() },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text("Catálogo") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close() }; onOpenCatalog() },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text("Despacho") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close() }; onOpenDispatch() },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )

                Divider(Modifier.padding(vertical = 8.dp))

                // ---- SECCIÓN CUENTA / NAVEGACIÓN ----
                NavigationDrawerItem(
                    label = { Text("Iniciar sesión") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close() }; onOpenLogin() },
                    icon = { Icon(Icons.Default.Login, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text("Registrarse") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close() }; onOpenRegister() },
                    icon = { Icon(Icons.Default.PersonAdd, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                NavigationDrawerItem(
                    label = { Text("Menú (versión anterior)") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close() }; onOpenLegacyMenu() },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )

                Divider(Modifier.padding(vertical = 8.dp))

                NavigationDrawerItem(
                    label = { Text("Cerrar sesión") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close() }; onSignOut() },
                    icon = { Icon(Icons.Default.ExitToApp, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
>>>>>>> 2679e68 (primera subida)
            }
        }
    ) {
        Scaffold(
            topBar = {
<<<<<<< HEAD
                TopAppBar(
                    title = { Text(titleForRoute(currentRoute)) },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                if (drawerState.isOpen) drawerState.close() else drawerState.open()
                            }
                        }) { Icon(Icons.Filled.Menu, contentDescription = "Menú") }
=======
                CenterAlignedTopAppBar(
                    title = { Text("Inicio") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Abrir menú")
                        }
>>>>>>> 2679e68 (primera subida)
                    }
                )
            }
        ) { innerPadding ->
<<<<<<< HEAD
            NavHost(
                navController = navController,
                startDestination = Routes.HOME,
                modifier = Modifier.padding(innerPadding)
            ) {
                // 🔹 Aquí llamas a tus pantallas REALES
                composable(Routes.HOME) { MainActivity() }              // Bienvenida
                composable(Routes.REGISTER) { RegisterScreen() }      // tu registro real
                composable(Routes.CATALOG) { CatalogScreen() }        // tu catálogo real
                composable(Routes.DISPATCH) { DispatchScreen() }      // tu cálculo de despacho real
                composable(Routes.TEMP) { TemperatureActivity() }       // tu control de temperatura real
            }
=======
            WelcomeContent(
                displayName = displayName,
                email = email,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(20.dp)
            )
>>>>>>> 2679e68 (primera subida)
        }
    }
}

<<<<<<< HEAD
// título dinámico según la ruta
private fun titleForRoute(route: String?): String = when (route) {
    Routes.REGISTER -> "Registro"
    Routes.CATALOG -> "Catálogo"
    Routes.DISPATCH -> "Despacho"
    Routes.TEMP -> "Temperatura"
    else -> "Inicio"
=======
@Composable
private fun WelcomeContent(
    displayName: String,
    email: String,
    modifier: Modifier = Modifier
) {
    val gradient = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary.copy(alpha = 0.10f),
            MaterialTheme.colorScheme.surface
        )
    )

    Box(
        modifier = modifier.background(gradient),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "¡Bienvenido, $displayName!",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(8.dp))
                if (email.isNotBlank()) {
                    Text(
                        text = email,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(Modifier.height(20.dp))

                Text(
                    text = "Tenemos disponibles las siguientes funciones:",
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(12.dp))

                // ✅ Solo texto (sin botones ni íconos)
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("• Sistema de ubicación")
                    Text("• Calcular distancia")
                    Text("• Control de temperatura")
                    Text("• Catálogo")
                    Text("• Despacho")
                }
            }
        }
    }
>>>>>>> 2679e68 (primera subida)
}
