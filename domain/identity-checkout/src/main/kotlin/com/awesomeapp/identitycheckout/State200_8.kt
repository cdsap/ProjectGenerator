package com.awesomeapp.identitycheckout

sealed class State200_8 {
    data object Loading : State200_8()
    data class Success(val data: String) : State200_8()
    data class Error(val message: String) : State200_8()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
