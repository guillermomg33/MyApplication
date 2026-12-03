package com.example.myapplication.ui.theme.vistas

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.time.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun PreparandoCafe(modifier: Modifier = Modifier) {
    // Variables
    var start by remember { mutableStateOf(false) }
    val progress by animateFloatAsState(
        targetValue = if (start) 1f else 0f,
        animationSpec = tween(10000)
    )
    LaunchedEffect(Unit) {
        start = true
        delay(10000.milliseconds)
    }

    // Interfaz
    Column(
        Modifier
            .fillMaxSize()
            .background(color = Color(237, 232, 208))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Tu café se está preparando...",
            fontSize = 35.sp,
            lineHeight = 40.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Image(
            painter = painterResource(id = R.drawable.tcafe),
            contentDescription = "Taza de café",
            modifier = modifier.size(200.dp, 150.dp),
            contentScale = ContentScale.Crop
        )
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .padding(horizontal = 20.dp),
            color = Color(0xFF8B4513),
            trackColor = Color(0xFFD2B48C)
        )
        Button(
            onClick = {},
            modifier
                .fillMaxWidth()
                .padding(20.dp),
            enabled = if (progress != 1.0F) false else true,
            colors = ButtonDefaults.buttonColors(containerColor =
                Color(139, 69, 19))
        ) {
            Text(
                text = "Pendiente de recogida",
                fontSize = 20.sp,
                color = Color.White
            )
        }
    }
}