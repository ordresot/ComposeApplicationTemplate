package com.ordresot.composetemplate.presentation.main

import com.ordresot.composetemplate.core.presentation.base.StateConverter
import javax.inject.Inject

class MainScreenConverter @Inject constructor() :
    StateConverter<MainScreenState, MainScreenUiState> {

    override fun uiMap(state: MainScreenState): MainScreenUiState = state.run {
        when {
            isError -> MainScreenUiState.Error
            else -> {
                MainScreenUiState.Content(
                    ""
                )
            }
        }
    }

}
