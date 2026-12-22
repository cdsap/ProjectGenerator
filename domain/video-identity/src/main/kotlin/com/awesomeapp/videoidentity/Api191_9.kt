package com.awesomeapp.videoidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api191_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api191_9 API"
    }
}
