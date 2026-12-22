package com.awesomeapp.postcheckout

sealed class State207_4 {
    data object Loading : State207_4()
    data class Success(val data: String) : State207_4()
    data class Error(val message: String) : State207_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
