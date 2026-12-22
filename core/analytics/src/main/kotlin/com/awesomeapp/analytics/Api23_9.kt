package com.awesomeapp.analytics

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api23_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api23_9 API"
    }
}
