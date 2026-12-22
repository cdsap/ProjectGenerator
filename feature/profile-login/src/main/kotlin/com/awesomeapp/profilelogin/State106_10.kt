package com.awesomeapp.profilelogin

sealed class State106_10 {
    data object Loading : State106_10()
    data class Success(val data: String) : State106_10()
    data class Error(val message: String) : State106_10()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
