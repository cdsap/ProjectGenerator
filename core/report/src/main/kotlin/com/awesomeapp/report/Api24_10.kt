package com.awesomeapp.report

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api24_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api24_10 API"
    }
}
