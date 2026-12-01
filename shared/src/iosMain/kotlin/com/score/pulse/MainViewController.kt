package com.score.pulse

import androidx.compose.ui.window.ComposeUIViewController
import com.score.pulse.app.App
import com.score.pulse.app.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = { initKoin() }
) { App() }
