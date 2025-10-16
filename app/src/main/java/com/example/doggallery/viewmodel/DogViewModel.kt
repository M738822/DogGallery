package com.example.doggallery.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.doggallery.model.DogPhoto
import com.example.doggallery.network.DogApi
import kotlinx.coroutines.launch
import java.io.IOException

// Estado de la UI: Loading, Success con datos, o Error
sealed interface DogUiState {
    data class Success(val photos: List<DogPhoto>) : DogUiState  // Éxito: lista de fotos
    object Error : DogUiState                                     // Error en la carga
    object Loading : DogUiState                                   // Estado de carga
}

// ViewModel que maneja los datos de la UI
class DogViewModel : ViewModel() {
    var dogUiState: DogUiState by mutableStateOf(DogUiState.Loading)
        private set

    init {
        getDogPhotos()  // Al iniciar, obtiene las fotos de perros
    }

    // Función para obtener fotos desde la API
    private fun getDogPhotos() {
        viewModelScope.launch {  // Lanza una corrutina para petición asíncrona
            dogUiState = try {
                val listResult = DogApi.retrofitService.getPhotos()  // Llamada a la API
                DogUiState.Success(listResult)  // Actualiza estado a Success con los datos
            } catch (e: IOException) {
                DogUiState.Error  // Si hay fallo de red, actualiza estado a Error
            }
        }
    }
}

