package com.awesomeapp.maplogin

sealed class State136_4 {
    data object Loading : State136_4()
    data class Success(val data: String) : State136_4()
    data class Error(val message: String) : State136_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
