package com.meuprojeto.routes

import com.meuprojeto.models.Developer
import com.meuprojeto.repository.DeveloperRepository
import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.developerRoutes(repo: DeveloperRepository = DeveloperRepository()) {
    route("/developers") {
        get {
            val name = call.request.queryParameters["name"]
            if (name != null) {
                call.respond(repo.findByName(name))
            } else {
                call.respond(repo.findAll())
            }
        }

        get("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
                ?: return@get call.respond(HttpStatusCode.BadRequest, "ID inválido")
            val developer = repo.findById(id)
                ?: return@get call.respond(HttpStatusCode.NotFound, "Desenvolvedora não encontrada")
            call.respond(developer)
        }

        post {
            val developer = call.receive<Developer>()
            val created = repo.create(developer)
            call.respond(HttpStatusCode.Created, created)
        }

        put("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
                ?: return@put call.respond(HttpStatusCode.BadRequest, "ID inválido")
            val developer = call.receive<Developer>()
            if (repo.update(id, developer)) {
                call.respond(HttpStatusCode.OK, developer.copy(id = id))
            } else {
                call.respond(HttpStatusCode.NotFound, "Desenvolvedora não encontrada")
            }
        }

        delete("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
                ?: return@delete call.respond(HttpStatusCode.BadRequest, "ID inválido")
            if (repo.delete(id)) {
                call.respond(HttpStatusCode.NoContent)
            } else {
                call.respond(HttpStatusCode.NotFound, "Desenvolvedora não encontrada")
            }
        }
    }
}