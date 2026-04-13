package com.meuprojeto.plugins

import com.meuprojeto.routes.developerRoutes
import com.meuprojeto.routes.gameRoutes
import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        developerRoutes()
        gameRoutes()
    }
}