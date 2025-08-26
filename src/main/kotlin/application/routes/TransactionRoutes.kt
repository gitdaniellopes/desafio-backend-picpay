package application.routes

import application.payloads.requests.CreateTransactionRequest
import domain.services.TransactionService
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receiveNullable
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.server.routing.route

fun Route.transactionsRoutes(transactionService: TransactionService) {
    route("/transactions") {
        create(transactionService)
    }
}

fun Route.create(transactionService: TransactionService) {
    post {
        val request = call.receiveNullable<CreateTransactionRequest>()
        if (request != null) {
            val simpleResponse = transactionService.create(request)
            if (simpleResponse.isSuccessful) {
                call.respond(HttpStatusCode.Created, simpleResponse)
            } else {
                call.respond(HttpStatusCode.BadRequest, simpleResponse)
            }
        } else {
            call.respond(HttpStatusCode.BadRequest, "Erro na request")
        }
    }
}