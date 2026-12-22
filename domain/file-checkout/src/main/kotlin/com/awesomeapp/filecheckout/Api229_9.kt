package com.awesomeapp.filecheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api229_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api229_9 API"
    }
}
