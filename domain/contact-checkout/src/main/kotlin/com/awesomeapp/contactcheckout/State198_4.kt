package com.awesomeapp.contactcheckout

sealed class State198_4 {
    data object Loading : State198_4()
    data class Success(val data: String) : State198_4()
    data class Error(val message: String) : State198_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
