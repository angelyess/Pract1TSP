package com.example.practica1.ViewModel

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Act1(mainVM: MainViewModel, modifier: Modifier = Modifier) {

    var changeColor by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Práctica 1: Hilos y Corrutinas", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        
        Spacer(modifier = Modifier.height(20.dp))

        // Botón para probar si la UI está bloqueada
        // Intenta presionar este botón mientras se ejecuta cada proceso
        Button(
            onClick = { changeColor = !changeColor },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (changeColor) Color.Blue else Color.Red
            )
        ) {
            Text(text = "Cambiar Color (Prueba de UI)")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = mainVM.resultState, fontWeight = FontWeight.Medium)
        Text(text = "Contador 1: ${mainVM.countTime1} [s]")
        Text(text = "Contador 2: ${mainVM.countTime2} [s]")

        Spacer(modifier = Modifier.height(20.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(20.dp))

        // 1. PROGRAMACIÓN SECUENCIAL (BLOQUEANTE)
        Button(
            onClick = { mainVM.bloqueoApp() },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
        ) {
            Text(text = "1. Bloqueo (Secuencial)")
        }
        Text("Congela la pantalla", fontSize = 12.sp)

        Spacer(modifier = Modifier.height(10.dp))

        // 2. PROGRAMACIÓN CONCURRENTE (SERIAL)
        Button(onClick = { mainVM.fetchData() }) {
            Text(text = "2. Corrutina Secuencial")
        }
        Text("No congela, pero van en orden", fontSize = 12.sp)

        Spacer(modifier = Modifier.height(10.dp))

        // 3. PROGRAMACIÓN CONCURRENTE (PARALELA)
        Button(
            onClick = { mainVM.fetchDataConcurrent() },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF388E3C))
        ) {
            Text(text = "3. Corrutina Concurrente")
        }
        Text("No congela y van al mismo tiempo", fontSize = 12.sp)

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { mainVM.cancelarContadores() },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
        ) {
            Text(text = "Reiniciar / Cancelar")
        }
        Button(onClick = { mainVM.ejecutarSecuencialN(2) }) {
            Text("Secuencial N")
        }

        Button(onClick = { mainVM.ejecutarSecuencialN(4) }) {
            Text("Secuencial 2N")
        }

        Button(onClick = { mainVM.ejecutarConcurrenteN(2) }) {
            Text("Concurrente N")
        }

        Button(onClick = { mainVM.ejecutarConcurrenteN(4) }) {
            Text("Concurrente 2N")
        }
    }
}
