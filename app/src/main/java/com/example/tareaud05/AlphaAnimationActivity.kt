package com.example.tareaud05

import android.app.Activity
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlphaAnimation(navController: NavController){
    Scaffold(
        // Barra superior
        topBar = {
            TopAppBar(
                title = { Text("Animación de Alfa") },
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
            AlphaAnimationLogic()
        }
    }
}

@Composable
fun AlphaAnimationLogic() {
    // Variable para controlar si la opacidad está activa o no
    var animateAlpha by rememberSaveable {
        mutableStateOf(true)
    }
    // animateFloatAsState calcula los valores intermedios automáticamente
    val alpha by animateFloatAsState(
        // Si es true es opaco, si es false es semitransparente
        targetValue = if (animateAlpha) 1f else 0.3f,
        label = "alphaAnimation"
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Caja con el texto que se hace semitransparente
        Box(
            modifier = Modifier.graphicsLayer(alpha = alpha)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.secondaryContainer)
        ) {
            Text(
                text = "Animación Alfa",
                style = MaterialTheme.typography.displayLarge,
                modifier = Modifier.padding(20.dp)
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        // Boton para hacer semitransparente la caja superior
        Button(
            onClick = { animateAlpha = !animateAlpha }
        ) {
            Text(text = "Cambiar Opacidad")
        }
    }
}