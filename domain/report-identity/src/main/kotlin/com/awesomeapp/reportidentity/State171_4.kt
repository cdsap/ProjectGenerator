package com.awesomeapp.reportidentity

sealed class State171_4 {
    data object Loading : State171_4()
    data class Success(val data: String) : State171_4()
    data class Error(val message: String) : State171_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
