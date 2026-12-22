package com.awesomeapp.sharecheckout

sealed class State212_4 {
    data object Loading : State212_4()
    data class Success(val data: String) : State212_4()
    data class Error(val message: String) : State212_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
