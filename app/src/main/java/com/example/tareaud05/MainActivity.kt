package com.example.tareaud05

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tareaud05.ui.theme.TareaUD05Theme
import com.example.tareaud05.navigation.Navigation
import com.example.tareaud05.navigation.Routes

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TareaUD05Theme {
                Navigation()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuPrincipal(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Menú Principal")
                },
                navigationIcon = {
                    val context = LocalContext.current
                    IconButton(onClick = {
                        val activity = context as? Activity
                        activity?.finish()
                    }) { // Botón cerrar
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Cerrar")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp), // Margen general
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo en la parte superior
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "logo",
                modifier = Modifier.size(200.dp,150.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(50.dp))
            // Botón para animación de color
            Button(
                onClick = { navController.navigate(Routes.ColorAnimation.route) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier.fillMaxWidth().padding(8.dp).height(50.dp)
            ) {
                Text(
                    text = "Animación de Color",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            // Botón para animación de alfa
            Button(
                onClick = { navController.navigate(Routes.AlphaAnimation.route) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier.fillMaxWidth().padding(8.dp).height(50.dp)
            ) {
                Text(
                    text = "Animación de Alfa",
                    style = MaterialTheme.typography.labelLarge

                )
            }

            // Botón para animación de visibilidad
            Button(
                onClick = { navController.navigate(Routes.VisibilityAnimation.route) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier.fillMaxWidth().padding(8.dp).height(50.dp)
            ) {
                Text(
                    text = "Animación de Visibilidad",
                    style = MaterialTheme.typography.labelLarge
                    )
            }

            // Botón para animación de contador
            Button(
                onClick = { navController.navigate(Routes.CounterAnimation.route) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier.fillMaxWidth().padding(8.dp).height(50.dp)
            ) {
                Text(
                    text = "Animación de Contador",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            // Botón para crossfade
            Button(
                onClick = { navController.navigate(Routes.CrossfadeAnimation.route) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier.fillMaxWidth().padding(8.dp).height(50.dp)
            ) {
                Text(
                    text = "Crossfade",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            // Botón para texto expandible
            Button(
                onClick = { navController.navigate(Routes.ExpandableAnimation.route) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier.fillMaxWidth().padding(8.dp).height(50.dp)
            ) {
                Text(
                    text = "Texto Expandible",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}