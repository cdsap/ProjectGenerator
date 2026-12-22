package com.awesomeapp.login

sealed class State3_4 {
    data object Loading : State3_4()
    data class Success(val data: String) : State3_4()
    data class Error(val message: String) : State3_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
