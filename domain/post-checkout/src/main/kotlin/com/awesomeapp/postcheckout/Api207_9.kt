package com.awesomeapp.postcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api207_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api207_9 API"
    }
}
