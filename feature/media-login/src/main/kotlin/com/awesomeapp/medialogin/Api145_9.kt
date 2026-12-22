package com.awesomeapp.medialogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api145_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api145_9 API"
    }
}
