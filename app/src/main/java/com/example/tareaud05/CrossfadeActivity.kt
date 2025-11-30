package com.example.tareaud05

import android.app.Activity
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrossfadeAnimation(navController: NavController) {
    Scaffold(
        // Barra superior
        topBar = {
            TopAppBar(
                title = { Text("Crossfade") },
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
            CrossfadeAnimationLogic()
        }
    }
}

@Composable
fun CrossfadeAnimationLogic() {
    // Variable que guarda si es Manga o Anime
    var visibleContent by rememberSaveable {
        mutableStateOf("Manga")
    }
    // Animación Crossfade entre dos cajas con texto
    Crossfade(
        targetState = visibleContent,
        label = "",
        modifier = Modifier.clickable {
            visibleContent =
                if (visibleContent == "Manga") "Anime" else "Manga"
        }
            .padding(20.dp)
    ) { screen ->
        when (screen) {
            "Manga" -> Box(
                modifier = Modifier.background(MaterialTheme.colorScheme.secondaryContainer).fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "Manga",
                    style = MaterialTheme.typography.displayLarge,
                    modifier = Modifier.padding(20.dp),
                    textAlign = TextAlign.Center
                )
            }
            "Anime" -> Box(
                modifier = Modifier.background(MaterialTheme.colorScheme.tertiaryContainer).fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Anime",
                    style = MaterialTheme.typography.displayLarge,
                    modifier = Modifier.padding(20.dp),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}