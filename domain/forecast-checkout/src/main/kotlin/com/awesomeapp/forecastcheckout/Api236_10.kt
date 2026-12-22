package com.awesomeapp.forecastcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api236_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api236_10 API"
    }
}
