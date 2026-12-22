package com.awesomeapp.pushcart

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api246_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api246_9 API"
    }
}
