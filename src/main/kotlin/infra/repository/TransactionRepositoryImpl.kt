package infra.repository

import com.mongodb.client.model.Sorts
import domain.entity.TransactionEntity
import domain.repository.TransactionRepository
import infra.database.DatabaseConnection
import kotlinx.coroutines.flow.toList

class TransactionRepositoryImpl(
    databaseConnection: DatabaseConnection
) : TransactionRepository {

    private val transactionsCollection = databaseConnection.database
        .getCollection<TransactionEntity>("transactions")

    override suspend fun findAll(): List<TransactionEntity> {
        return transactionsCollection.find().sort(Sorts.descending(TransactionEntity::createAt.name)).toList()
    }

    override suspend fun create(transactionEntity: TransactionEntity): Boolean {
        return transactionsCollection.insertOne(transactionEntity).wasAcknowledged()
    }
}