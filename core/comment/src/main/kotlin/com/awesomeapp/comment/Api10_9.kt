package com.awesomeapp.comment

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api10_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api10_9 API"
    }
}
