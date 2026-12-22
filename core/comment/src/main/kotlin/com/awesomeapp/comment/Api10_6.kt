package com.awesomeapp.comment

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api10_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api10_6 API"
    }
}
