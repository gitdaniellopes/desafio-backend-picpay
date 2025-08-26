package plugins

import di.ClientHttpModule
import di.DatabaseModule
import di.RepositoryModule
import di.ServiceModule
import io.ktor.server.application.Application
import io.ktor.server.application.install
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger

fun Application.configureFrameworks() {

    val modules = DatabaseModule.module +
            RepositoryModule.module +
            ServiceModule.module +
            ClientHttpModule.module

    install(Koin) {
        slf4jLogger()
        modules(modules)
    }
}
