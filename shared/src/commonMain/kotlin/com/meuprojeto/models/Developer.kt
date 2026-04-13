package com.meuprojeto.models

import kotlinx.serialization.Serializable

@Serializable
data class Developer(
    val id: Int = 0,
    val name: String,
    val country: String,
)