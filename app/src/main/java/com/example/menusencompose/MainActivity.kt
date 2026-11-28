package com.example.menusencompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.menusencompose.ui.theme.MenusEnComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MenusEnComposeTheme {
                AppNav()
            }
        }
    }
}

@Composable
fun CustomScaffold(navController: NavController) {
    var contador by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = { CustomTopBar(onProfileClick = { navController.navigate("perfil") }) },
        bottomBar = { CustomBottomBar(navController) },
        floatingActionButton = { CustomFAB(onClick = { contador++ }) },
        content = { padding -> CustomContent(padding, contador) }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(onProfileClick: () -> Unit) {
    TopAppBar(
        navigationIcon = {
            IconButton(onClick = { /*TODO*/ }) {
                Icon(imageVector = Icons.Rounded.Menu, contentDescription = null)
            }
        },
        title = { Text(text = "Sample Title") },
        actions = {
            IconButton(onClick = { /*TODO*/ }) {
                Icon(imageVector = Icons.Rounded.Search, contentDescription = null)
            }
            IconButton(onClick = onProfileClick) {
                Icon(imageVector = Icons.Outlined.AccountCircle, contentDescription = null)
            }
        }
    )
}

@Composable
fun CustomBottomBar(navController: NavController) {
    BottomAppBar {
        IconButton(
            onClick = { navController.navigate("ajustes") },
            modifier = Modifier.weight(1f)
        ) {
            Icon(Icons.Filled.Settings, contentDescription = "Ajustes")
        }
        IconButton(
            onClick = { navController.navigate("info") },
            modifier = Modifier.weight(1f)
        ) {
            Icon(Icons.Filled.Info, contentDescription = "Información")
        }
        IconButton(
            onClick = { navController.navigate("favoritos") },
            modifier = Modifier.weight(1f)
        ) {
            Icon(Icons.Filled.Favorite, contentDescription = "Favoritos")
        }
        IconButton(
            onClick = { navController.navigate("papelera") },
            modifier = Modifier.weight(1f)
        ) {
            Icon(Icons.Filled.Delete, contentDescription = "Papelera")
        }
    }
}

@Composable
fun CustomFAB(onClick: () -> Unit) {
    FloatingActionButton(onClick = onClick) {
        Text(fontSize = 24.sp, text = "+")
    }
}

@Composable
fun CustomContent(padding: PaddingValues, contador: Int) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(24.dp)
    ) {
        Text(text = "My app content")
        Text(text = "Veces que apretaste el botón: $contador", fontSize = 20.sp)
    }
}

@Composable
fun AppNav() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { CustomScaffold(navController) }
        composable("perfil") { ProfileScreen(navController) }
        composable("ajustes") { SimpleScreen("Ajustes", navController) }
        composable("info") { SimpleScreen("Información", navController) }
        composable("favoritos") { SimpleScreen("Favoritos", navController) }
        composable("papelera") { SimpleScreen("Papelera", navController) }
    }
}

@Composable
fun ProfileScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(24.dp)
    ) {
        Text(text = "Perfil de usuario", fontSize = 24.sp)
        Text(text = "Nombre: Tu nombre")
        Text(text = "Correo: tucorreo@ejemplo.com")
        Button(onClick = { navController.popBackStack() }) {
            Text(text = "Volver")
        }
    }
}

@Composable
fun SimpleScreen(title: String, navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(24.dp)
    ) {
        Text(text = title, fontSize = 24.sp)
        Text(text = "Esta es la vista de $title")
        Button(onClick = { navController.popBackStack() }) {
            Text(text = "Volver")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CustomScaffoldPreview() {
    MenusEnComposeTheme {
        AppNav()
    }
}