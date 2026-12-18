package com.inspiredandroid.betabase

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import org.maplibre.compose.desktop.ProvideMapPresentationHost
import org.maplibre.compose.desktop.rememberAwtComposeMapPresentationHost

fun main() {
    System.setProperty("apple.awt.application.appearance", "system")
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "Betabase",
        ) {
            // The map draws with this window's graphics context.
            ProvideMapPresentationHost(host = rememberAwtComposeMapPresentationHost(window)) {
                BetabaseApp()
            }
        }
    }
}
