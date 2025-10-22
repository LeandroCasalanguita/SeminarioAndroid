package com.example.seminario.ddl.ViewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.seminario.ddl.Data.JuegoRepository
import com.example.seminario.ddl.Model.Juego
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class JuegoViewModel @Inject constructor(
    private val juegoRepository: JuegoRepository
): ViewModel() {
    private val _loading = MutableStateFlow(false)
    val loading = _loading.asStateFlow()
    private val _error = MutableStateFlow(false)
    val error = _error.asStateFlow()
    private val _juego = MutableStateFlow<Juego?>(null)
    val juego = _juego.asStateFlow()
    private val _juegos = MutableStateFlow<List<Juego>>(emptyList())
    val juegos = _juegos.asStateFlow()

    fun getJuego(id: Int){
        viewModelScope.launch {
            val juego : Juego? = juegoRepository.getJuego(id)
            if(juego != null){

                _juego.value = juego
            }
        }
    }

    fun getJuegos() {
        viewModelScope.launch {
            try {
                _loading.value = true

                val resp = juegoRepository.getJuegos()

                val juegosResponse = resp

                val lista = juegosResponse?.results
                    ?.map { it.toJuego() }
                    ?: emptyList()

                _juegos.value = lista

            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = true
            } finally {
                _loading.value = false
            }
        }
    }

    fun cargarJuegos(
        genres: String? = null,
        platforms: String? = null,
        ordering: String? = null
    ) {
        viewModelScope.launch {
            try {
                _loading.value = true
                _error.value = false

                val response = juegoRepository.getJuegos(genres, platforms, ordering)
                val lista = response?.results?.map { it.toJuego() } ?: emptyList()

                _juegos.value = lista

            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = true
            } finally {
                _loading.value = false
            }
        }
    }
}