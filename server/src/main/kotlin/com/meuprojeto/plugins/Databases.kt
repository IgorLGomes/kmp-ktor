package com.meuprojeto.plugins

import com.meuprojeto.repository.Developers
import com.meuprojeto.repository.Games
import io.ktor.server.application.*
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction

fun Application.configureDatabases() {
    val url      = System.getenv("DB_URL")      ?: "jdbc:h2:mem:test;DB_CLOSE_DELAY=-1"
    val driver   = System.getenv("DB_DRIVER")   ?: "org.h2.Driver"
    val user     = System.getenv("DB_USER")     ?: ""
    val password = System.getenv("DB_PASSWORD") ?: ""

    Database.connect(url, driver, user, password)

    transaction {
        SchemaUtils.create(Developers, Games)
    }
}