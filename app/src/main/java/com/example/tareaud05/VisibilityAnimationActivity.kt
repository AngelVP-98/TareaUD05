package com.example.tareaud05

import android.app.Activity
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VisibilityAnimation(navController: NavController) {
    Scaffold(
        // Barra superior
        topBar = {
            TopAppBar(
                title = { Text("Animación de Visibilidad") },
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
            VisibilityAnimationLogic()
        }
    }
}

@Composable
fun VisibilityAnimationLogic() {
    // Variable para controlar si esta visible o no
    var visible by rememberSaveable {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // AnimatedVisibility controla automáticamente las animaciones de entrada y salida cuando visible cambia
        AnimatedVisibility(visible = visible) {
            Text(
                text = "Visibilidad",
                style = MaterialTheme.typography.displayLarge,
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .padding(20.dp)
                    .fillMaxWidth()
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
        // Botón para cambiar la visibilidad
        Button(
            onClick = { visible = !visible }
        ) {
            Text(text = if (visible) "Ocultar" else "Mostrar")
        }
    }
}