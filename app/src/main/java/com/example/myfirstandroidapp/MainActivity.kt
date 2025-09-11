package com.example.myfirstandroidapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement // Para organizar elementos en Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color // Para el color transparente del Scaffold
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext // Para acceder al Context
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource // Importar stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp // Para el espaciado
import com.example.myfirstandroidapp.R
import com.example.myfirstandroidapp.ui.theme.MyFirstAndroidAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyFirstAndroidAppTheme {
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.marcianito_android),
                        contentDescription = "Background Image",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        containerColor = Color.Transparent
                    ) { innerPadding ->
                        Column(
                            modifier = Modifier
                                .padding(innerPadding) // Aplicar el padding del Scaffold
                                .fillMaxSize(), // Llenar el espacio disponible en el Scaffold
                            verticalArrangement = Arrangement.Center, // Centrar verticalmente
                            horizontalAlignment = Alignment.CenterHorizontally // Centrar horizontalmente
                        ) {
                            Greeting(
                                text = stringResource( R.string.title),
                            )
                            // Obtenemos el contexto actual para usarlo en el Toast
                            val context = LocalContext.current
                            Button(
                                onClick = {
                                    // Acción al hacer clic en el botón
                                    Toast.makeText(context, "Botón presionado!", Toast.LENGTH_SHORT).show()
                                },
                                modifier = Modifier.padding(top = 16.dp) // Añadir un poco de espacio arriba
                            ) {
                                Text(text = stringResource(id = R.string.button_text))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    MyFirstAndroidAppTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Greeting("Android Preview")
                Button(onClick = { /* No action in preview */ }) {
                    Text(text = "Texto de Botón Preview") // Puedes poner un texto literal para la preview
                }
            }
        }
    }
}