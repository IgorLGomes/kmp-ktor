package com.meuprojeto

import com.meuprojeto.plugins.configureDatabases
import com.meuprojeto.plugins.configureRouting
import com.meuprojeto.plugins.configureSwagger
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*

fun main() {
    embeddedServer(Netty, port = SERVER_PORT, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    install(ContentNegotiation) {
        json()
    }
    configureDatabases()
    configureRouting()
    configureSwagger()
}