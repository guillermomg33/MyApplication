package com.example.myapplication.ui.theme.vistas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun IndiceMasaCorporal(modifier: Modifier = Modifier) {
    // Variables: peso, estatura y resultado
    var peso by rememberSaveable { mutableStateOf("")}
    var altura by rememberSaveable { mutableStateOf("")}
    var resultado by rememberSaveable { mutableStateOf("")}

    // Layout -> Column(Titulo, dos TextField, botón Calcular y resultado
    Column(
        modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Card(

        ) {
            Text(
                text = "Índice de Masa Corporal"
            )
            TextField(
                value = peso,
                onValueChange = {peso = it},
                label = { Text(text = "Introduce el peso")},
                modifier = Modifier.padding(20.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )
            TextField(
                value = altura,
                onValueChange = {altura = it},
                label = { Text(text = "Introduce la altura")},
                modifier = Modifier.padding(20.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
            )
            Button(onClick = {
                resultado = (peso.toDouble() / (Math.pow(altura.toDouble(), 2.0))).toString()
            }) {
                Text(
                    text = "Calcular",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}