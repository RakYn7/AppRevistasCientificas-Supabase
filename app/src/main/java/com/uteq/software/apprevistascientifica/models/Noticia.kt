package com.uteq.software.apprevistascientifica.models

import kotlinx.serialization.Serializable

@Serializable
data class Noticia(
    val id: Int = 0,
    val categoria: String = "",
    val titulo: String = "",
    val fecha: String = "",
    val imagen_url: String = "",
    val enlace_url: String = ""
)