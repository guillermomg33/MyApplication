package com.example.myapplication.ui.theme.vistas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SeleccionCafe(modifier: Modifier = Modifier) {
    // Variables
    var selectedCoffee by rememberSaveable { mutableStateOf("") }
    val coffees = listOf(
        "Café americano" to "Strong black coffee",
        "Café con leche" to "Coffee with hot milk",
        "Cappuccino" to "Coffee with milk foam",
        "Latte" to "Coffee with milk and a touch of foam",
        "Mocaccino" to "Coffee with chocolate and milk"
    )

    // Layout
    Column(
        Modifier
            .fillMaxSize()
            .background(color = Color(237, 232, 208))
            .padding(20.dp)
    ) {
        LazyColumn(
            Modifier
                .fillMaxWidth().weight(1f)
                .background(color = Color(237, 232, 208))
                .padding(8.dp)
        ) {
            item {
                Text(
                    text = "Select your coffee",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    color = Color(139, 69, 19)
                )
            }
            items(coffees) { (nombre, descripcion) ->
                val isSelected = selectedCoffee == nombre
                Card(
                    Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(
                        1.dp, if (!isSelected) Color.LightGray
                        else Color(139, 69, 19)
                    )
                ) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(12.dp)
                    ) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                text = nombre,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = descripcion,
                                color = Color.Gray
                            )
                        }
                        RadioButton(
                            selected = isSelected,
                            onClick = { selectedCoffee = nombre },
                            colors = RadioButtonDefaults.colors(Color(139, 69, 19))
                        )
                    }
                }
            }
        }
        Button(
            onClick = {},
            modifier.fillMaxWidth().padding(12.dp),

            colors = ButtonDefaults.buttonColors(containerColor = Color(139, 69, 19))
        ) {
            Text(
                text = "Continue",
                fontSize = 20.sp,
                color = Color.White
            )
        }
    }
}