package com.awesomeapp.task

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api28_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api28_10 API"
    }
}
