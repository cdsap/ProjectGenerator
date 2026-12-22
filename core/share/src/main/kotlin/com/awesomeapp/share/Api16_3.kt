package com.awesomeapp.share

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api16_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api16_3 API"
    }
}
