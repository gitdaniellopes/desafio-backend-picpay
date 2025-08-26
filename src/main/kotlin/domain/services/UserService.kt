package domain.services

import application.mappers.toUserEntity
import application.payloads.requests.CreateUserRequest
import application.payloads.responses.SimpleResponse
import domain.repository.UserRepository

class UserService(
    private val userRepository: UserRepository
) {
    suspend fun create(createUserRequest: CreateUserRequest): SimpleResponse {

        val existUserWithEmailOrCpf = userRepository.isExistsUserWithEmailAndCpf(
            createUserRequest.email, createUserRequest.cpf
        )
        if (existUserWithEmailOrCpf) {
            return SimpleResponse(isSuccessful = false, message = "Email ou CPF já cadastrados")
        }

        val userEntity = createUserRequest.toUserEntity()
        val response = userRepository.create(userEntity)
        return if (response) {
            SimpleResponse(isSuccessful = true, message = "cadastro realizado com sucesso")
        } else {
            SimpleResponse(isSuccessful = false, message = "Erro ao realizar o cadastro")
        }
    }
}