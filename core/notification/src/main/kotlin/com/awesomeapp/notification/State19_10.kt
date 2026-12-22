package com.awesomeapp.notification

sealed class State19_10 {
    data object Loading : State19_10()
    data class Success(val data: String) : State19_10()
    data class Error(val message: String) : State19_10()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
