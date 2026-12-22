package com.awesomeapp.podcastcontact

sealed class State92_8 {
    data object Loading : State92_8()
    data class Success(val data: String) : State92_8()
    data class Error(val message: String) : State92_8()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
