package com.awesomeapp.sharelogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api114_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api114_9 API"
    }
}
