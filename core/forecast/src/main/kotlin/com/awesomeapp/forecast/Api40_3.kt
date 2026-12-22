package com.awesomeapp.forecast

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api40_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api40_3 API"
    }
}
