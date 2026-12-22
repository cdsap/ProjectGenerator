package com.awesomeapp.forecastcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api89_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api89_9 API"
    }
}
