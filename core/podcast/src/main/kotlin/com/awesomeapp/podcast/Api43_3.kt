package com.awesomeapp.podcast

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api43_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api43_3 API"
    }
}
