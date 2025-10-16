package com.example.doggallery.model

import kotlinx.serialization.Serializable

@Serializable
data class DogPhoto(
    val id: String,           // Identificador único de cada imagen de perro
    val url: String,          // URL donde se encuentra la imagen del perro
    val width: Int? = null,   // Ancho de la imagen (nulo por que la API no lo envía)
    val height: Int? = null   // Alto de la imagen (también nulo)
)
