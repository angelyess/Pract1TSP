package com.example.practica1.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.system.measureTimeMillis


class MainViewModel: ViewModel() {

    var resultState by mutableStateOf("Esperando acción...")
        private set
    var countTime1 by mutableStateOf(0)
        private set
    var countTime2 by mutableStateOf(0)
        private set
    var n by mutableStateOf(2)

    private var job: Job? = null

    // 1. Programación Secuencial (Bloqueante)
    // Este método usa el hilo principal. Si se llama directamente desde un botón, 
    // congelará la UI porque el hilo encargado de pintar la pantalla está "durmiendo".
    fun bloqueoApp() {
        resultState = "Iniciando proceso bloqueante (5s)..."
        // Simulamos un proceso pesado de forma síncrona/secuencial
        Thread.sleep(5000) 
        resultState = "Respuesta obtenida (UI estuvo congelada)"
    }

    // 2. Programación Concurrente (Secuencial dentro de Corrutina)
    // No bloquea la UI porque corre en una corrutina, pero los procesos internos 
    // son secuenciales (uno tras otro).
    fun fetchData() {
        cancelarContadores()
        resultState = "Ejecutando Secuencial (Contador 1 -> Contador 2)"
        job = viewModelScope.launch {
            ejecutarContador1()
            ejecutarContador2()
            resultState = "Procesos secuenciales terminados"
        }
    }

    // 3. Programación Concurrente (Paralela/Asíncrona)
    // No bloquea la UI y ambos procesos corren al mismo tiempo.
    fun fetchDataConcurrent() {
        cancelarContadores()
        resultState = "Ejecutando Concurrente (Ambos al mismo tiempo)"
        job = viewModelScope.launch {
            // Lanzamos dos corrutinas hijas para que corran en paralelo
            launch { ejecutarContador1() }
            launch { ejecutarContador2() }
        }
    }

    private suspend fun ejecutarContador1() {
        for (i in 1..5) {
            delay(1000)
            countTime1 = i
        }
    }

    private suspend fun ejecutarContador2() {
        for (i in 1..5) {
            delay(1000)
            countTime2 = i
        }
    }

    fun cancelarContadores() {
        job?.cancel()
        countTime1 = 0
        countTime2 = 0
        resultState = "Procesos reiniciados/cancelados"
    }
    fun ejecutarSecuencialN(veces: Int) {
        cancelarContadores()
        resultState = "Secuencial x$veces"

        job = viewModelScope.launch {
            val tiempo = measureTimeMillis {
                repeat(veces) {
                    ejecutarContador1()
                    ejecutarContador2()
                }
            }

            resultState = "Secuencial x$veces terminado en ${tiempo} ms"
        }
    }
    fun ejecutarConcurrenteN(veces: Int) {
        cancelarContadores()
        resultState = "Concurrente x$veces"

        job = viewModelScope.launch {
            val tiempo = measureTimeMillis {
                repeat(veces) {
                    launch { ejecutarContador1() }
                    launch { ejecutarContador2() }
                }
            }

            resultState = "Concurrente x$veces terminado en ${tiempo} ms"
        }
    }
}
