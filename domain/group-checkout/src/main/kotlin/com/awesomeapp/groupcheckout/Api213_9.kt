package com.awesomeapp.groupcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api213_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api213_9 API"
    }
}
