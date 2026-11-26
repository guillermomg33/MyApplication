package com.example.myapplication.ui.theme.vistas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Notificaciones(modifier: Modifier = Modifier) {
    // Layout -> Column
    Column(
        modifier
            .fillMaxSize()
            .background(Color.LightGray)
            .padding(8.dp) // Ocupa el ancho con 8dp
    ) {
        Card(
            modifier
                .fillMaxSize()
                .padding(8.dp),
            colors = CardDefaults.cardColors(Color.White)
        ) {
            Text(
                text = "Notificaciones",
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Activa o desactiva las notificaciones según tus preferencias.",
                fontSize = 20.sp
            )
        }
    }
}