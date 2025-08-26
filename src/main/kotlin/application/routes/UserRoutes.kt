package application.routes

import application.payloads.requests.CreateUserRequest
import domain.services.UserService
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.server.routing.route

fun Route.userRoutes(userService: UserService) {
    route("/users") {
        create(userService)
    }
}

fun Route.create(userService: UserService) {
    post {

        val request = call.receive<CreateUserRequest>()
        val simpleResponse = userService.create(request)
        if (simpleResponse.isSuccessful) {
            call.respond(HttpStatusCode.Created, simpleResponse)
        } else {
            call.respond(HttpStatusCode.BadRequest, simpleResponse)
        }
    }
}