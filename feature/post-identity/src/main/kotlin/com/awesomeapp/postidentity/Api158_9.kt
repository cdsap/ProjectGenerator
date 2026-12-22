package com.awesomeapp.postidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api158_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api158_9 API"
    }
}
