package com.awesomeapp.taskcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api77_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api77_9 API"
    }
}
