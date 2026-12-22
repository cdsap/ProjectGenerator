package com.awesomeapp.article

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api42_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api42_9 API"
    }
}
