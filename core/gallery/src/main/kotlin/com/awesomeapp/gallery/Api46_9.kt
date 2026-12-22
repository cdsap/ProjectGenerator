package com.awesomeapp.gallery

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api46_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api46_9 API"
    }
}
