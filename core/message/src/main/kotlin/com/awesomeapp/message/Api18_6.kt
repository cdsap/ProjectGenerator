package com.awesomeapp.message

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api18_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api18_6 API"
    }
}
