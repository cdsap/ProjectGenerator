package com.awesomeapp.galleryidentity

sealed class State193_4 {
    data object Loading : State193_4()
    data class Success(val data: String) : State193_4()
    data class Error(val message: String) : State193_4()

    companion object {
        fun loading() = Loading
        fun success(data: String) = Success(data)
        fun error(message: String) = Error(message)
    }
}
