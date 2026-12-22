package com.awesomeapp.videoidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api191_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api191_6 API"
    }
}
