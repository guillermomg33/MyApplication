package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.vistas.Azucar
import com.example.myapplication.ui.theme.vistas.Calculadora
import com.example.myapplication.ui.theme.vistas.Dado
import com.example.myapplication.ui.theme.vistas.IndiceMasaCorporal
import com.example.myapplication.ui.theme.vistas.Notificaciones
import com.example.myapplication.ui.theme.vistas.PreparandoCafe
import com.example.myapplication.ui.theme.vistas.SeleccionCafe

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //Greeting("Android")
                    //IndiceMasaCorporal()
                    Dado(modifier = Modifier.padding(innerPadding))
                    //Calculadora(modifier = Modifier.padding(innerPadding))
                    //Notificaciones(modifier = Modifier.padding(innerPadding))
                    //SeleccionCafe(modifier = Modifier.padding(innerPadding))
                    //Azucar(modifier = Modifier.padding(innerPadding))
                    //PreparandoCafe(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}