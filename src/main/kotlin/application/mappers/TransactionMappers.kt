package application.mappers

import application.payloads.requests.CreateTransactionRequest
import domain.entity.TransactionEntity

fun CreateTransactionRequest.toTransactionEntity(senderId: String, receiverId: String): TransactionEntity {
    return TransactionEntity(
        value = value,
        senderId = senderId,
        receiverId = receiverId,
    )
}