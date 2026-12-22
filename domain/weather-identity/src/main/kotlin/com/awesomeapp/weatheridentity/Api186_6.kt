package com.awesomeapp.weatheridentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api186_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api186_6 API"
    }
}
