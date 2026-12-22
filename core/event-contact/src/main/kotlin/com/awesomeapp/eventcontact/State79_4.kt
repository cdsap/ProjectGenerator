package com.awesomeapp.eventcontact

sealed class State79_4 {
    data object Loading : State79_4()
    data class Success(val data: String) : State79_4()
    data class Error(val message: String) : State79_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
