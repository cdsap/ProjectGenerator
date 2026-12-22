package com.awesomeapp.messageidentity

sealed class State165_4 {
    data object Loading : State165_4()
    data class Success(val data: String) : State165_4()
    data class Error(val message: String) : State165_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
