package com.meuprojeto.routes

import com.meuprojeto.models.Game
import com.meuprojeto.repository.GameRepository
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.gameRoutes(repo: GameRepository = GameRepository()) {
    route("/games") {
        get {
            val title = call.request.queryParameters["title"]
            if (title != null) {
                call.respond(repo.findByTitle(title))
            } else {
                call.respond(repo.findAll())
            }
        }

        get("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
                ?: return@get call.respond(HttpStatusCode.BadRequest, "ID inválido")
            val game = repo.findById(id)
                ?: return@get call.respond(HttpStatusCode.NotFound, "Jogo não encontrado")
            call.respond(game)
        }

        post {
            val game = call.receive<Game>()
            val created = repo.create(game)
            call.respond(HttpStatusCode.Created, created)
        }

        put("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
                ?: return@put call.respond(HttpStatusCode.BadRequest, "ID inválido")
            val game = call.receive<Game>()
            if (repo.update(id, game)) {
                call.respond(HttpStatusCode.OK, game.copy(id = id))
            } else {
                call.respond(HttpStatusCode.NotFound, "Jogo não encontrado")
            }
        }

        delete("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
                ?: return@delete call.respond(HttpStatusCode.BadRequest, "ID inválido")
            if (repo.delete(id)) {
                call.respond(HttpStatusCode.NoContent)
            } else {
                call.respond(HttpStatusCode.NotFound, "Jogo não encontrado")
            }
        }
    }
}