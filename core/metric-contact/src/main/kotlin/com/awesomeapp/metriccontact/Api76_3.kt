package com.awesomeapp.metriccontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api76_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api76_3 API"
    }
}
