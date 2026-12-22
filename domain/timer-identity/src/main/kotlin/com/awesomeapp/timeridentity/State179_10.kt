package com.awesomeapp.timeridentity

sealed class State179_10 {
    data object Loading : State179_10()
    data class Success(val data: String) : State179_10()
    data class Error(val message: String) : State179_10()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
