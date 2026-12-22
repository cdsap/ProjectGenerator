package com.awesomeapp.alarm

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api31_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api31_9 API"
    }
}
