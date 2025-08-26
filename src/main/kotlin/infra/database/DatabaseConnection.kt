package infra.database

import com.mongodb.kotlin.client.coroutine.MongoClient

class DatabaseConnection {

    private val connectionString = ""

    private val mongoClient = MongoClient.create(connectionString)
    val database = mongoClient.getDatabase("transactions_db")
}