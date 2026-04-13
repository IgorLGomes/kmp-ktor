package com.meuprojeto.models

import kotlinx.serialization.Serializable

@Serializable
data class Game(
    val id: Int = 0,
    val title: String,
    val genre: String,
    val developerId: Int,
)