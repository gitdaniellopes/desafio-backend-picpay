package application.validators

import application.payloads.requests.CreateTransactionRequest
import io.ktor.server.plugins.requestvalidation.RequestValidationConfig
import io.ktor.server.plugins.requestvalidation.ValidationResult

fun RequestValidationConfig.createTransactionRequestValidator() {
    validate<CreateTransactionRequest> { createTransactionRequest ->

        val errors = listOfNotNull(
            "O valor precisa ser maior do que 0".takeIf { createTransactionRequest.value <= 0 },
            "O campo sender é obrigatorio".takeIf { createTransactionRequest.senderId.isBlank() },
            "O campo receiver é obrigatorio".takeIf { createTransactionRequest.receiverId.isBlank() },
        )
        if (errors.isEmpty()) ValidationResult.Valid
        else ValidationResult.Invalid(errors)
    }
}