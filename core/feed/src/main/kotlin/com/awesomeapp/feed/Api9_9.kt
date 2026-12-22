package com.awesomeapp.feed

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api9_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api9_9 API"
    }
}
