package com.awesomeapp.listlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api135_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api135_9 API"
    }
}
