package com.awesomeapp.session

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api22_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api22_9 API"
    }
}
