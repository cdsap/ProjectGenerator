package com.awesomeapp.grouplogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api115_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api115_9 API"
    }
}
