package com.awesomeapp.note

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api35_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api35_9 API"
    }
}
