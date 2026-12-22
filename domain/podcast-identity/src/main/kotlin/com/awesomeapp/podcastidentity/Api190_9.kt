package com.awesomeapp.podcastidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api190_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api190_9 API"
    }
}
