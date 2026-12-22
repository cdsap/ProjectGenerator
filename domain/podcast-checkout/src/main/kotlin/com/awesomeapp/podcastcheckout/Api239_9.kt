package com.awesomeapp.podcastcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api239_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api239_9 API"
    }
}
