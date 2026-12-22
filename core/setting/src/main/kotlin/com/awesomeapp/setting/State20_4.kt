package com.awesomeapp.setting

sealed class State20_4 {
    data object Loading : State20_4()
    data class Success(val data: String) : State20_4()
    data class Error(val message: String) : State20_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
