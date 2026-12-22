package com.awesomeapp.app

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api251_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api251_3 API"
    }
}
