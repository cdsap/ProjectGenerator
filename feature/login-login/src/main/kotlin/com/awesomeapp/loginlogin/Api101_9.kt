package com.awesomeapp.loginlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api101_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api101_9 API"
    }
}
