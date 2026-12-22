package com.awesomeapp.loglogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api123_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api123_9 API"
    }
}
