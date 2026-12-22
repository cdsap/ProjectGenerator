package com.awesomeapp.pushidentity

sealed class State148_4 {
    data object Loading : State148_4()
    data class Success(val data: String) : State148_4()
    data class Error(val message: String) : State148_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
