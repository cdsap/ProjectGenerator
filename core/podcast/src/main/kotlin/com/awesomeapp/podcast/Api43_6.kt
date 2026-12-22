package com.awesomeapp.podcast

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api43_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api43_6 API"
    }
}
