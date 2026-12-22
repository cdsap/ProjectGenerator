package com.awesomeapp.loginidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api150_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api150_9 API"
    }
}
