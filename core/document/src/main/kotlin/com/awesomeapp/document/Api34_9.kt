package com.awesomeapp.document

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api34_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api34_9 API"
    }
}
