package com.awesomeapp.forecastlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api138_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api138_3 API"
    }
}
