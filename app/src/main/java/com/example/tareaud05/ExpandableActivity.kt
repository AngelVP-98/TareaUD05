package com.example.tareaud05

import android.app.Activity
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
fun ExpandableAnimation(navController: NavController) {
    Scaffold(
        // Barra superior
        topBar = {
            TopAppBar(
                title = { Text("Texto Expandible") },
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
            ExpandableAnimationLogic()
        }
    }
}

@Composable
fun ExpandableAnimationLogic() {
    // Variable para saber si está expandido o no
    var expanded by rememberSaveable { mutableStateOf(false) }

    Column(
        verticalArrangement = Arrangement.Top,
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .animateContentSize(
                animationSpec = tween(
                    durationMillis = 500,
                    easing = LinearEasing
                )
            )
            .background(MaterialTheme.colorScheme.tertiaryContainer)
        ) {
        // Fila con el titulo y el botón leer más
        Row(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Lorem Ipsum", style = MaterialTheme.typography.titleMedium)
            TextButton(onClick = { expanded = !expanded }) {
                Text(text = if (expanded) "Menos." else "Leer más...")
            }
        }
        // Si la variable expanded es verdadera, muestra el texto
        if (expanded) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Cras faucibus blandit convallis." +
                "Proin dictum volutpat nunc in malesuada. Quisque non bibendum ligula, id placerat lectus. " +
                "Proin sit amet porta orci. Fusce faucibus ornare finibus. Vivamus a elit ligula. Suspendisse eget malesuada velit, id dictum dui. " +
                " Integer eros elit, elementum non odio a, sollicitudin ullamcorper nibh."
            )
        }
    }
}