package com.awesomeapp.weathercheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api235_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api235_9 API"
    }
}
