package com.ordresot.composetemplate.presentation.main.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.ordresot.composetemplate.core.presentation.ui.ComposeApplicationTheme
import com.ordresot.composetemplate.presentation.main.MainScreenAction
import com.ordresot.composetemplate.presentation.main.MainScreenUiState

@Composable
fun Content(
    uiState: MainScreenUiState,
    onAction: (MainScreenAction) -> Unit,
) {

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ContentPreview() {
    ComposeApplicationTheme {
        Content(
            uiState = MainScreenUiState.Content(
                sampleField = ""
            ),
            onAction = {},
        )
    }
}
