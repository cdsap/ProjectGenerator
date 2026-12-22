package com.awesomeapp.identity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api4_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api4_7 API"
    }
}
