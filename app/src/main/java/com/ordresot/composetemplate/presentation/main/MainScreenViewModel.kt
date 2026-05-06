package com.ordresot.composetemplate.presentation.main

import com.ordresot.composetemplate.presentation.navigation.NavigationEffect
import com.ordresot.composetemplate.core.presentation.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainScreenViewModel @Inject constructor(
) : BaseViewModel<MainScreenState, MainScreenUiState, MainScreenAction, NavigationEffect>(
    MainScreenConverter(),
    MainScreenState(),
) {
    override fun onAction(action: MainScreenAction) {
        when (action) {
            is MainScreenAction.SampleObject -> {}
            is MainScreenAction.SampleClass -> {}
        }
    }
}
