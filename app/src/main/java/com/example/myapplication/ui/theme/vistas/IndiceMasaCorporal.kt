package com.example.myapplication.ui.theme.vistas

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.pow

@Composable
fun IndiceMasaCorporal(modifier: Modifier = Modifier) {
    // Variables, peso, estatura y resultado
    var peso by rememberSaveable { mutableStateOf("")}
    var altura by rememberSaveable { mutableStateOf("")}
    var resultado by rememberSaveable { mutableDoubleStateOf(0.0) }

    // Layout -> Column(Titulo, dos TextField, botón Calcular y resultado
    Column(
        modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 64.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Índice de Masa Corporal",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )
        TextField(
            value = peso,
            onValueChange = {peso = it},
            label = { Text(text = "Introduce tu peso en kg")},
            modifier = Modifier.padding(20.dp),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )
        TextField(
            value = altura,
            onValueChange = {altura = it},
            label = { Text(text = "Introduce tu altura en metros")},
            modifier = Modifier.padding(20.dp),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )
        Button(onClick = {
            resultado = (peso.toDouble() / (altura.toDouble().pow(2.0)))
        }) {
            Text(
                text = "Calcular",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
        }
        TextField(
            value = calcularIMC(resultado),
            onValueChange = { calcularIMC(resultado) },
            label = { Text(text = "El resultado es") },
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
            readOnly = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )
    }
}

fun calcularIMC(imc: Double): String = when {
    imc < 16 -> "Delgadez severa"
    imc < 17 -> "Delgadez moderada"
    imc < 18.5 -> "Delgadez leve"
    imc < 25 -> "Peso normal"
    imc < 30 -> "Sobrepeso"
    imc < 35 -> "Obesidad leve"
    imc < 40 -> "Obesidad moderada"
    else -> "Obesidad mórbida"
}