package com.awesomeapp.todoidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api183_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api183_9 API"
    }
}
