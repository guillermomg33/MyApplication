package com.example.myapplication.ui.theme.vistas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Notificaciones(modifier: Modifier = Modifier) {
    // Variables
    var checkedM by rememberSaveable() { mutableStateOf(false) }
    var checkedP by rememberSaveable() { mutableStateOf(false) }
    var checkedN by rememberSaveable() { mutableStateOf(false) }

    // Layout
    Column(
        modifier
            // Ocupa toda la pantalla
            .fillMaxSize()
            .background(Color.LightGray)
            .padding(8.dp) // Ocupa el ancho con 8dp
    ) {
        Card(
            modifier
                .fillMaxSize()
                .padding(8.dp),
            colors = CardDefaults.cardColors(Color.White),
            shape = RoundedCornerShape(24.dp)) {
            Column(
                modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 48.dp)
            ) {
                Spacer(modifier.height(24.dp))
                Text(
                    text = "Notificaciones",
                    fontSize = 35.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 8.dp)
                )
                Text(
                    text = "Activa o desactiva las notificaciones según tus preferencias.",
                    fontSize = 20.sp
                )
                Spacer(modifier.height(32.dp))
                Row(
                    modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    // Fila 1
                    Column(modifier.weight(1f)) {
                        Text(
                            text = "Notificaciones de mensaje",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Recibir alertas cuando recibas un nuevo mensaje"
                        )
                    }
                    Switch(
                        checked = checkedM,
                        onCheckedChange = { checkedM = it },
                        colors = SwitchDefaults.colors(Color(100, 149, 237))
                    )
                }
                Spacer(modifier.height(16.dp))
                Row(
                    modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    // Fila 2
                    Column(modifier.weight(1f)) {
                        Text(
                            text = "Notificaciones de promociones",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Recibir alertas cuando haya promociones disponibles"
                        )
                    }
                    Switch(
                        checked = checkedP,
                        onCheckedChange = { checkedP = it },
                        colors = SwitchDefaults.colors(Color(100, 149, 237))
                    )
                }
                Spacer(modifier.height(16.dp))
                Row(
                    modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    // Fila 3
                    Column(modifier.weight(1f)) {
                        Text(
                            text = "Notificaciones de novedades",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Recibir alertas cuando hay novedades o actualizaciones"
                        )
                    }
                    Switch(
                        checked = checkedN,
                        onCheckedChange = { checkedN = it },
                        colors = SwitchDefaults.colors(Color(100, 149, 237))
                    )
                }
            }
        }
    }
}