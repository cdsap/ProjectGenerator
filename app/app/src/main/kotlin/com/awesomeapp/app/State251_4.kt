package com.awesomeapp.app

sealed class State251_4 {
    data object Loading : State251_4()
    data class Success(val data: String) : State251_4()
    data class Error(val message: String) : State251_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
