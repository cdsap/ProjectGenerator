package com.awesomeapp.podcastcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api239_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api239_6 API"
    }
}
