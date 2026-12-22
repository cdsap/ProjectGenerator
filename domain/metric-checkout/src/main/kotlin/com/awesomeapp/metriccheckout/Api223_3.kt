package com.awesomeapp.metriccheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api223_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api223_3 API"
    }
}
