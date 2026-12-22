package com.awesomeapp.event

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api30_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api30_9 API"
    }
}
