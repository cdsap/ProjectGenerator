package com.awesomeapp.filelogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api131_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api131_3 API"
    }
}
