package io.github.hvtklab.heroai.dashboard

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpTimeout

fun main(args: Array<String>) {
    val portIndex = args.indexOf("--port")
    val port = if (portIndex < 0) 18420 else requireNotNull(args.getOrNull(portIndex + 1)?.toIntOrNull())
    require(port in 1..65535)
    HttpClient(CIO) {
        expectSuccess = true
        install(HttpTimeout) { requestTimeoutMillis = 4_000 }
    }.use { client ->
        application {
            Window(onCloseRequest = ::exitApplication, title = "Hero Social") {
                Dashboard(client, "http://127.0.0.1:$port")
            }
        }
    }
}
