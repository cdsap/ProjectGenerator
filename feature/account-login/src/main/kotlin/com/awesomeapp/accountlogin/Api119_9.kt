package com.awesomeapp.accountlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api119_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api119_9 API"
    }
}
