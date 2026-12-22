package com.awesomeapp.fileidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api180_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api180_7 API"
    }
}
