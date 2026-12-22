package com.awesomeapp.weatherlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api137_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api137_3 API"
    }
}
