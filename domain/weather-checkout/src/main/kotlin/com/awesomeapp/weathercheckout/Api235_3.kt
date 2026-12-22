package com.awesomeapp.weathercheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api235_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api235_3 API"
    }
}
