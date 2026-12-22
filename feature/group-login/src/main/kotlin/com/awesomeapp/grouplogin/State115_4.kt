package com.awesomeapp.grouplogin

sealed class State115_4 {
    data object Loading : State115_4()
    data class Success(val data: String) : State115_4()
    data class Error(val message: String) : State115_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
