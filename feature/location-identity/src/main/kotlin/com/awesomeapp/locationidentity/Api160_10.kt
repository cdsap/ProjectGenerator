package com.awesomeapp.locationidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api160_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api160_10 API"
    }
}
