package com.awesomeapp.share

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api16_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api16_10 API"
    }
}
