package com.awesomeapp.analyticscheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api219_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api219_3 API"
    }
}
