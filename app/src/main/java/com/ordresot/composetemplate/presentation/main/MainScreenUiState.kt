package com.ordresot.composetemplate.presentation.main

import androidx.compose.runtime.Immutable

@Immutable
interface MainScreenUiState {
    data class Content(
        val sampleField: String
    ) : MainScreenUiState
    data object Error : MainScreenUiState
}
