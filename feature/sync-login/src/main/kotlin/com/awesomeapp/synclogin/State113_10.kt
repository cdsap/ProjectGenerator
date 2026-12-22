package com.awesomeapp.synclogin

sealed class State113_10 {
    data object Loading : State113_10()
    data class Success(val data: String) : State113_10()
    data class Error(val message: String) : State113_10()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
