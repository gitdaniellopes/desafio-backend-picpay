package domain.repository

import domain.entity.UserEntity

interface UserRepository {
    suspend fun findById(id: String): UserEntity?
    suspend fun create(userEntity: UserEntity): Boolean
    suspend fun update(userEntity: UserEntity): Boolean
    suspend fun isExistsUserWithEmailAndCpf(email: String, cpf: String): Boolean
}