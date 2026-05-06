package com.ordresot.composetemplate.core.presentation.base

interface StateConverter<T, U> {

    fun uiMap(state: T): U
}
