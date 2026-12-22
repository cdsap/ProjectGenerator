package com.awesomeapp.logincart

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api248_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api248_7 API"
    }
}
