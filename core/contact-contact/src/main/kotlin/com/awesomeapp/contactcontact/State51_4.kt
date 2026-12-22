package com.awesomeapp.contactcontact

sealed class State51_4 {
    data object Loading : State51_4()
    data class Success(val data: String) : State51_4()
    data class Error(val message: String) : State51_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
