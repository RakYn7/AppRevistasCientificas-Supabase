package com.uteq.software.apprevistascientifica.models

import kotlinx.serialization.Serializable

@Serializable
data class VideoYoutube(
    val id: Int = 0,
    val titulo: String = "",
    val fecha: String = "",
    val miniatura_url: String = "",
    val youtube_url: String = ""
)