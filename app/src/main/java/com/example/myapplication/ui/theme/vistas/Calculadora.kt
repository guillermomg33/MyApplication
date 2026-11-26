package com.example.myapplication.ui.theme.vistas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Calculadora (modifier: Modifier = Modifier) {
    // Variables
    var num1 by rememberSaveable { mutableStateOf("")}
    var num2 by rememberSaveable { mutableStateOf("")}
    var resultado by rememberSaveable { mutableStateOf("")}

    // Layout -> Column(propiedades) { (Card, Text, etc.) }
    Column(
        // Aquí tomamos el modifier que ya teníamos
        modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier
                .padding(20.dp)
                .background(color = Color.LightGray),
            shape = RectangleShape,
            elevation = CardDefaults.elevatedCardElevation(8.dp),
        ) {
            Text(
                text = "Mi calculadora",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = modifier.fillMaxWidth()
            )
            TextField(
                value = num1,
                onValueChange = {num1 = it},
                label = { Text(text = "Introduce un número")},
                modifier = Modifier.padding(20.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )
            TextField(
                value = num2,
                onValueChange = {num2 = it},
                label = { Text(text = "Introduce otro número")},
                modifier = Modifier.padding(20.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )
            Row(
                modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(onClick = { resultado = (num1.toDouble() + num2.toDouble()).toString()}) {
                    Text(
                        text = "+",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Button(onClick = { resultado = (num1.toDouble() - num2.toDouble()).toString()}) {
                    Text(
                        text = "-",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Button(onClick = { resultado = (num1.toDouble() * num2.toDouble()).toString()}) {
                    Text(
                        text = "*",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Button(onClick = { resultado = (num1.toDouble() / num2.toDouble()).toString()}) {
                    Text(
                        text = "/",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                // Limpia los datos y el resultado
                Button(
                    onClick = {
                        num1 = ""
                        num2 = ""
                        resultado = ""
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Magenta)
                ) {
                    Text(
                        text = "AC",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            // TextField para el resultado, sólo lectura
            TextField(
                value = resultado,
                onValueChange = { resultado },
                label = { Text(text = "El resultado es") },
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                readOnly = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )
            Spacer(modifier.size(10.dp))
        }
    }
}