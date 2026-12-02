package com.example.myapplication.ui.theme.vistas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import kotlin.random.Random

@Composable
fun Dado(modifier: Modifier = Modifier) {
    // Variables
    var num by rememberSaveable { mutableStateOf("")}

    // UI: columna, una card, la imagen variable y el botón
    Column(
        // Modifier existente
        modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier
                .padding(20.dp)
                .background(color = Color.White),
            shape = RectangleShape,
            elevation = CardDefaults.elevatedCardElevation(8.dp),
        ) {
            Image(
                painter = painterResource(id = R.drawable.dado_1),
                contentDescription = "Dado 1",
                modifier.size(150.dp)
            )
            // Spacer para separar imagen y botón
            Spacer(modifier.size(10.dp))
            Button(onClick = {
                //
                tirarDado()
            }) {
                Text(
                    text = "¡Tira el dado!",
                    fontSize = 25.sp
                )
            }
        }
    }
}

fun tirarDado() {
    // Generamos un número aleatorio
    var random = Random.nextInt(1, 6)

    // Cambiamos la imagen dependiendo del número
}