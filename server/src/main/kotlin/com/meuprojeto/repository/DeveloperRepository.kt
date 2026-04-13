package com.meuprojeto.repository

import com.meuprojeto.models.Developer
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction

object Developers : Table("developers") {
    val id      = integer("id").autoIncrement()
    val name    = varchar("name", 255)
    val country = varchar("country", 100)

    override val primaryKey = PrimaryKey(id)
}

class DeveloperRepository {

    fun findAll(): List<Developer> = transaction {
        Developers.selectAll().map(::toDeveloper)
    }

    fun findById(id: Int): Developer? = transaction {
        Developers.selectAll()
            .where { Developers.id eq id }
            .singleOrNull()?.let(::toDeveloper)
    }

    fun findByName(name: String): List<Developer> = transaction {
        Developers.selectAll()
            .where { Developers.name like "%$name%" }
            .map(::toDeveloper)
    }

    fun create(developer: Developer): Developer = transaction {
        val newId = Developers.insert {
            it[Developers.name]    = developer.name
            it[Developers.country] = developer.country
        }[Developers.id]
        developer.copy(id = newId)
    }

    fun update(id: Int, developer: Developer): Boolean = transaction {
        Developers.update({ Developers.id eq id }) {
            it[Developers.name]    = developer.name
            it[Developers.country] = developer.country
        } > 0
    }

    fun delete(id: Int): Boolean = transaction {
        Developers.deleteWhere { Developers.id eq id } > 0
    }

    private fun toDeveloper(row: ResultRow) = Developer(
        id      = row[Developers.id],
        name    = row[Developers.name],
        country = row[Developers.country],
    )
}