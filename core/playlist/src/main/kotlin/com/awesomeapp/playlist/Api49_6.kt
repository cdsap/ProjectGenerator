package com.awesomeapp.playlist

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api49_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api49_6 API"
    }
}
