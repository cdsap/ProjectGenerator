package com.awesomeapp.weather

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api39_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api39_9 API"
    }
}
