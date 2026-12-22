package com.awesomeapp.eventidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api177_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api177_9 API"
    }
}
