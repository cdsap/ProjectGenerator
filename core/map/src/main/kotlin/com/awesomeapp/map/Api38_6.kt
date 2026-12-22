package com.awesomeapp.map

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api38_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api38_6 API"
    }
}
