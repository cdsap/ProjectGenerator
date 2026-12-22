package com.awesomeapp.forecastidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api187_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api187_9 API"
    }
}
