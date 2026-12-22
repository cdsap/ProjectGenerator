package com.awesomeapp.synclogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api113_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api113_9 API"
    }
}
