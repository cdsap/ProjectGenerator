package com.awesomeapp.metriclogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api125_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api125_9 API"
    }
}
