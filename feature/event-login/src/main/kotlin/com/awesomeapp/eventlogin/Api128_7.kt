package com.awesomeapp.eventlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api128_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api128_7 API"
    }
}
