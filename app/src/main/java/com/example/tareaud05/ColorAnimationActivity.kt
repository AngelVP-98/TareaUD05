package com.example.tareaud05

import android.app.Activity
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.ui.platform.LocalContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ColorAnimation(navController: NavController) {
    Scaffold(
        // Barra superior
        topBar = {
            TopAppBar(
                title = { Text("Animación de Color") },
                navigationIcon = {
                    val context = LocalContext.current
                    IconButton(onClick = {
                        val activity = context as? Activity
                        activity?.finish()
                    }) { // Botón cerrar
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Cerrar")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        // Contenido principal con el padding del Scaffold
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues), // Respetar espacio de la barra superior
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Lógica de la animación
            ColorAnimationLogic()
        }
    }
}

@Composable
fun ColorAnimationLogic() {
    // Variable para controlar el cambio de color
    var animateColor by rememberSaveable {
        mutableStateOf(false)
    }
    // animateColorAsState calcula los colores intermedios automáticamente entre 2 colores
    val backgroudColor by animateColorAsState(
        targetValue = if (animateColor) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.tertiaryContainer,
        label = "backgroundColorAnimation"
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Texto que cambia el color del fondo
        Text(
            text = "Cambio Color",
            style = MaterialTheme.typography.displayLarge,
            modifier = Modifier.background(backgroudColor).padding(20.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))
        // Botón para cambiar el color del fondo
        Button(
            onClick = { animateColor = !animateColor }
        ) {
            Text(text = "Cambiar Color")
        }
    }
}

