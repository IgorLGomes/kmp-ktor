package com.meuprojeto.repository

import com.meuprojeto.models.Game
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction

object Games : Table("games") {
    val id          = integer("id").autoIncrement()
    val title       = varchar("title", 255)
    val genre       = varchar("genre", 100)
    val developerId = integer("developer_id").references(Developers.id)

    override val primaryKey = PrimaryKey(id)
}

class GameRepository {

    fun findAll(): List<Game> = transaction {
        Games.selectAll().map(::toGame)
    }

    fun findById(id: Int): Game? = transaction {
        Games.selectAll()
            .where { Games.id eq id }
            .singleOrNull()?.let(::toGame)
    }

    fun findByTitle(title: String): List<Game> = transaction {
        Games.selectAll()
            .where { Games.title like "%$title%" }
            .map(::toGame)
    }

    fun create(game: Game): Game = transaction {
        val newId = Games.insert {
            it[Games.title]       = game.title
            it[Games.genre]       = game.genre
            it[Games.developerId] = game.developerId
        }[Games.id]
        game.copy(id = newId)
    }

    fun update(id: Int, game: Game): Boolean = transaction {
        Games.update({ Games.id eq id }) {
            it[Games.title]       = game.title
            it[Games.genre]       = game.genre
            it[Games.developerId] = game.developerId
        } > 0
    }

    fun delete(id: Int): Boolean = transaction {
        Games.deleteWhere { Games.id eq id } > 0
    }

    private fun toGame(row: ResultRow) = Game(
        id          = row[Games.id],
        title       = row[Games.title],
        genre       = row[Games.genre],
        developerId = row[Games.developerId],
    )
}