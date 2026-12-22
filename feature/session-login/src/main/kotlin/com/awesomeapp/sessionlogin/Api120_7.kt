package com.awesomeapp.sessionlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api120_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api120_7 API"
    }
}
