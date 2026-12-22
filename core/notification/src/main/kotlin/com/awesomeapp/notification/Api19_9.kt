package com.awesomeapp.notification

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api19_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api19_9 API"
    }
}
