package com.awesomeapp.news

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api41_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api41_3 API"
    }
}
