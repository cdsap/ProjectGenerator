package com.awesomeapp.tasklogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api126_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api126_9 API"
    }
}
