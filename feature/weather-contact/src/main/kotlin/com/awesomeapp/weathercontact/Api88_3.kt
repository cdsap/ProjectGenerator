package com.awesomeapp.weathercontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api88_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api88_3 API"
    }
}
