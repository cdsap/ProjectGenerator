package com.awesomeapp.video

sealed class State44_8 {
    data object Loading : State44_8()
    data class Success(val data: String) : State44_8()
    data class Error(val message: String) : State44_8()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
