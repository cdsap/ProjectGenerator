package com.awesomeapp.metric

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api27_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api27_3 API"
    }
}
