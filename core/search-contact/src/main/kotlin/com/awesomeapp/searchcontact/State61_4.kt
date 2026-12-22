package com.awesomeapp.searchcontact

sealed class State61_4 {
    data object Loading : State61_4()
    data class Success(val data: String) : State61_4()
    data class Error(val message: String) : State61_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
