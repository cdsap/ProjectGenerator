package com.awesomeapp.search

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api12_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api12_7 API"
    }
}
