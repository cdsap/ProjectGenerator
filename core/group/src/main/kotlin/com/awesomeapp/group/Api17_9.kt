package com.awesomeapp.group

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api17_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api17_9 API"
    }
}
