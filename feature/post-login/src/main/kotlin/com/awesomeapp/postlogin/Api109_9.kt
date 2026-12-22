package com.awesomeapp.postlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api109_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api109_9 API"
    }
}
