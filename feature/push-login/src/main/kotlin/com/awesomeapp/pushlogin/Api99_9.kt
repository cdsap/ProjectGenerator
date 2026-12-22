package com.awesomeapp.pushlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api99_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api99_9 API"
    }
}
