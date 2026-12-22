package com.awesomeapp.audio

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api48_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api48_7 API"
    }
}
