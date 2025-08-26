package com.br.plugins

import io.ktor.server.application.Application
import io.ktor.server.netty.EngineMain
import plugins.configureFrameworks
import plugins.configureRequestValidation
import plugins.configureRouting
import plugins.configureSerialization
import plugins.configureStatusPage

fun main(args: Array<String>) {
    EngineMain.main(args)
}

fun Application.module() {
    configureFrameworks()
    configureSerialization()
    configureMonitoring()
    configureStatusPage()
    configureRequestValidation()
    configureRouting()
}
