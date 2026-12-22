package com.awesomeapp.messageidentity

sealed class State165_7 {
    data object Loading : State165_7()
    data class Success(val data: String) : State165_7()
    data class Error(val message: String) : State165_7()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
