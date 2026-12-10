package io.github.hvtklab.heroai.dashboard

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import io.ktor.client.HttpClient
import io.ktor.client.engine.js.Js
import io.ktor.client.plugins.HttpTimeout
import kotlinx.browser.document
import kotlinx.browser.window

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    val client = HttpClient(Js) {
        expectSuccess = true
        install(HttpTimeout) { requestTimeoutMillis = 4_000 }
    }
    ComposeViewport(document.body!!) {
        Dashboard(client, window.location.origin)
    }
}
