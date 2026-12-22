package com.awesomeapp.newscontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api90_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api90_9 API"
    }
}
