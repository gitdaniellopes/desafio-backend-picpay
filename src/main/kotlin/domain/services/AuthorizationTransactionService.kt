package domain.services

import application.payloads.responses.AuthorizationResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.isSuccess

class AuthorizationTransactionService(
    private val client: HttpClient,
) {
    suspend fun validate(): Boolean {
        return try {
            val response = client.get("https://util.devi.tools/api/v2/authorize")
            if (!response.status.isSuccess()) {
                println("Autorizador falhou: ${response.status}")
                return false
            } else {
                val body = response.body<AuthorizationResponse>()
                val result = body.status == "success" && body.data.authorization
                if (result) println("Autorização aprovada") else println("Autorização negada")
                result
            }
        } catch (e: Exception) {
            println("Erro ao sonsultar o autorizador: ${e.message}")
            false
        }
    }
}