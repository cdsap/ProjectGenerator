package com.awesomeapp.shareidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api163_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api163_9 API"
    }
}
