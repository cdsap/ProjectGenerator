package com.awesomeapp.podcastlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api141_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api141_3 API"
    }
}
