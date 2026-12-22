package com.awesomeapp.taskidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api175_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api175_9 API"
    }
}
