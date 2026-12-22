package com.awesomeapp.playlistcontact

sealed class State98_10 {
    data object Loading : State98_10()
    data class Success(val data: String) : State98_10()
    data class Error(val message: String) : State98_10()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
