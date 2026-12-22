package com.awesomeapp.notificationidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api166_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api166_6 API"
    }
}
