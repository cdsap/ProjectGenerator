package com.awesomeapp.settinglogin

sealed class State118_7 {
    data object Loading : State118_7()
    data class Success(val data: String) : State118_7()
    data class Error(val message: String) : State118_7()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
