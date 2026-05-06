package com.ordresot.composetemplate.presentation

import androidx.lifecycle.ViewModel
import com.ordresot.composetemplate.presentation.navigation.NavigationEffect
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class MainActivityViewModel @Inject constructor() : ViewModel() {
    private val _startDestination = MutableStateFlow<NavigationEffect?>(null)
    val startDestination: StateFlow<NavigationEffect?> = _startDestination

    init {
        determineStartDestination()
    }

    private fun determineStartDestination() {
        _startDestination.value = NavigationEffect.NavigateToMainNavGraph
    }
}