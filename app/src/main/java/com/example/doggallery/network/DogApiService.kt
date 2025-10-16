package com.example.doggallery.network

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.example.doggallery.model.DogPhoto
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET

private const val BASE_URL = "https://api.thedogapi.com/"  // URL base de la API de perros

// Configuración de Retrofit para hacer peticiones HTTP y convertir JSON automáticamente
private val retrofit = Retrofit.Builder()
    .addConverterFactory(Json.asConverterFactory("application/json".toMediaType())) // Convertidor JSON
    .baseUrl(BASE_URL)  // Se establece la URL base
    .build()

// Definición de la interfaz que describe las llamadas a la API
interface DogApiService {
    @GET("v1/images/search?limit=10")  // Endpoint para obtener 10 imágenes de perros
    suspend fun getPhotos(): List<DogPhoto>  // Función que retorna una lista de objetos DogPhoto
}

object DogApi {
    val retrofitService: DogApiService by lazy {
        retrofit.create(DogApiService::class.java)
    }
}


