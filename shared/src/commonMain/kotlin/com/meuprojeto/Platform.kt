package com.example.meuprojeto

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform