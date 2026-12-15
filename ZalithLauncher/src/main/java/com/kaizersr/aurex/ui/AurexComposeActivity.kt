package com.kaizersr.aurex.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

/**
 * Stage 1 host for the native Compose AUREX UI.
 * Engine wiring (real account/instance/PLAY data) is a later stage;
 * callbacks default to no-op except QUIT, which finishes the activity.
 */
class AurexComposeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AurexApp(
                callbacks = AurexCallbacks(
                    onQuit = { finish() }
                )
            )
        }
    }
}
