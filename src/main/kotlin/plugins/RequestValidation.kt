package plugins

import application.validators.createTransactionRequestValidator
import application.validators.createUserRequestValidator
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.plugins.requestvalidation.RequestValidation

fun Application.configureRequestValidation() {
    install(RequestValidation) {
        createUserRequestValidator()
        createTransactionRequestValidator()
    }
}