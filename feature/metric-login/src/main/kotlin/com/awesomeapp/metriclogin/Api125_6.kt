package com.awesomeapp.metriclogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api125_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api125_6 API"
    }
}
