package com.awesomeapp.accountcheckout

sealed class State217_4 {
    data object Loading : State217_4()
    data class Success(val data: String) : State217_4()
    data class Error(val message: String) : State217_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
