package com.awesomeapp.media

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api47_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api47_9 API"
    }
}
