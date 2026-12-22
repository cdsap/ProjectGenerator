package com.awesomeapp.eventidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api177_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api177_3 API"
    }
}
