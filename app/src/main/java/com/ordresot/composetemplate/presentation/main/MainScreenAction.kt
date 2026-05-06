package com.ordresot.composetemplate.presentation.main

sealed interface MainScreenAction {
    data object SampleObject : MainScreenAction
    data class SampleClass(val sampleVal: String) : MainScreenAction
}
