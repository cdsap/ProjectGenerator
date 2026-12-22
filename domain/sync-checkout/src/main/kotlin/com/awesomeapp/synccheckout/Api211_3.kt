package com.awesomeapp.synccheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api211_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api211_3 API"
    }
}
