package com.awesomeapp.audio

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api48_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api48_3 API"
    }
}
