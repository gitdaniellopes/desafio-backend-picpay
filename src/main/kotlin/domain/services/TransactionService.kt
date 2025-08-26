package domain.services

import application.mappers.toTransactionEntity
import application.payloads.requests.CreateTransactionRequest
import application.payloads.responses.SimpleResponse
import domain.entity.UserType
import domain.repository.TransactionRepository
import domain.repository.UserRepository
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

class TransactionService(
    private val transactionRepository: TransactionRepository,
    private val userRepository: UserRepository,
    private val notificationService: NotificationService,
    private val authorizationTransactionService: AuthorizationTransactionService
) {
    suspend fun create(createTransactionRequest: CreateTransactionRequest): SimpleResponse {

        val sender = userRepository.findById(createTransactionRequest.senderId)
            ?: return SimpleResponse(isSuccessful = false, message = "Pagador não encontrado")

        val receiver = userRepository.findById(createTransactionRequest.receiverId)
            ?: return SimpleResponse(isSuccessful = false, message = "Beneficiario nao encontrado")

        if (sender.userType == UserType.MERCHANT) {
            return SimpleResponse(isSuccessful = false, message = "Voce não pode realizar essa transação")
        }

        if (sender.balance < createTransactionRequest.value) {
            return SimpleResponse(isSuccessful = false, message = "Saldo insuficiente para realizar a transação")
        }

        val authorized = authorizationTransactionService.validate()
        if (!authorized) {
            return SimpleResponse(isSuccessful = false, message = "Transação nao autorizada pelo serviço externo.")
        }

        val transactionEntity = createTransactionRequest.toTransactionEntity(
            senderId = sender.id,
            receiverId = receiver.id,
        )

        val newSender = sender.copy(balance = sender.balance - createTransactionRequest.value)
        val newReceiver = receiver.copy(balance = receiver.balance + createTransactionRequest.value)

        val saved = transactionRepository.create(transactionEntity)
        if (!saved) return SimpleResponse(isSuccessful = false, message = "Erro ao salvar transação")

        val updateSender = userRepository.update(newSender)
        val updateReceiver = userRepository.update(newReceiver)

        if (!(updateSender && updateReceiver)) {
            return SimpleResponse(isSuccessful = false, message = "Erro ao atualizar dados")
        }

        coroutineScope {
            launch { notificationService.sent(email = sender.email, message = "Seu pagamento foi enviado") }
            launch { notificationService.sent(email = receiver.email, message = "Voce recebeu um pagamento") }
        }

        return SimpleResponse(isSuccessful = true, message = "Transação realizada com sucesso")
    }
}