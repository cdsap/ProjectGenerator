package com.awesomeapp.pushlogin

sealed class State99_4 {
    data object Loading : State99_4()
    data class Success(val data: String) : State99_4()
    data class Error(val message: String) : State99_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
