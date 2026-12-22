package com.awesomeapp.synccheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api211_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api211_9 API"
    }
}
