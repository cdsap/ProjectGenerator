package com.awesomeapp.profile

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api8_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api8_3 API"
    }
}
