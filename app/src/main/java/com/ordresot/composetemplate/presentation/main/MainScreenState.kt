package com.ordresot.composetemplate.presentation.main

data class MainScreenState(
    val isError: Boolean = false
) {

    fun stateAfterError(): MainScreenState =
        copy(
            isError = true
        )
}
