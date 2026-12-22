package com.awesomeapp.timercontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api81_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api81_9 API"
    }
}
