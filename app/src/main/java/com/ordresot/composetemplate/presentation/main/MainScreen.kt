package com.ordresot.composetemplate.presentation.main

import androidx.compose.runtime.Composable
import com.ordresot.composetemplate.presentation.navigation.NavigationEffect
import com.ordresot.composetemplate.core.presentation.base.BaseScreen
import com.ordresot.composetemplate.presentation.main.widget.Content

@Composable
fun MainScreen(
    viewModel: MainScreenViewModel,
    onNavigation: (NavigationEffect) -> Unit,
) = BaseScreen(viewModel, onNavigation) { uiState, onAction ->
    when (uiState) {
        MainScreenUiState.Error -> {

        }

        is MainScreenUiState.Content -> {
            Content(
                uiState = uiState,
                onAction = onAction,
            )
        }
    }
}
