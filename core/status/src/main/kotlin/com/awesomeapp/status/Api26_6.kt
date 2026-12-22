package com.awesomeapp.status

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api26_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api26_6 API"
    }
}
