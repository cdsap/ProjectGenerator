package com.awesomeapp.login

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api3_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api3_9 API"
    }
}
