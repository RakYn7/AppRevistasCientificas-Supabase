package com.uteq.software.apprevistascientifica.models

import kotlinx.serialization.Serializable

@Serializable
data class RevistaMensual(
    val id: Int = 0,
    val titulo: String = "",
    val fecha: String = "",
    val portada_url: String = "",
    val pdf_url: String = ""
)