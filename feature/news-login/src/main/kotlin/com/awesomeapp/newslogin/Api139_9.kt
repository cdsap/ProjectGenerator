package com.awesomeapp.newslogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api139_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api139_9 API"
    }
}
