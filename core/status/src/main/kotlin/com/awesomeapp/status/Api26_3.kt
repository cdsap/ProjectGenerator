package com.awesomeapp.status

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api26_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api26_3 API"
    }
}
