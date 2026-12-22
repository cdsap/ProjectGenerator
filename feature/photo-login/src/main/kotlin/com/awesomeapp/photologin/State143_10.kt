package com.awesomeapp.photologin

sealed class State143_10 {
    data object Loading : State143_10()
    data class Success(val data: String) : State143_10()
    data class Error(val message: String) : State143_10()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
