package com.awesomeapp.playlist

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api49_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api49_3 API"
    }
}
