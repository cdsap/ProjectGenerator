package com.awesomeapp.searchlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api110_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api110_9 API"
    }
}
