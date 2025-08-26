package infra.repository

import com.mongodb.client.model.Filters
import domain.entity.UserEntity
import domain.repository.UserRepository
import infra.database.DatabaseConnection
import kotlinx.coroutines.flow.firstOrNull
import org.bson.types.ObjectId

class UserRepositoryImpl(
    databaseConnection: DatabaseConnection
) : UserRepository {

    private val usersCollection = databaseConnection.database.getCollection<UserEntity>("users")

    override suspend fun findById(id: String): UserEntity? {
        val filter = Filters.eq("_id", ObjectId(id))
        return usersCollection.find(filter).firstOrNull()
    }

    override suspend fun create(userEntity: UserEntity): Boolean {
        return usersCollection.insertOne(userEntity).wasAcknowledged()
    }

    override suspend fun update(userEntity: UserEntity): Boolean {
        val filters = Filters.eq("_id", ObjectId(userEntity.id))
        val result = usersCollection.replaceOne(filters, userEntity)
        return result.wasAcknowledged()
    }

    override suspend fun isExistsUserWithEmailAndCpf(email: String, cpf: String): Boolean {
        val filters = Filters.or(
            Filters.eq(UserEntity::email.name, email),
            Filters.eq(UserEntity::cpf.name, cpf),
        )
        val userEntity = usersCollection.find(filters).firstOrNull()
        return userEntity != null
    }
}