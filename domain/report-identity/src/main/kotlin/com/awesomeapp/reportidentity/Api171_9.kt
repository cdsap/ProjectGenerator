package com.awesomeapp.reportidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api171_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api171_9 API"
    }
}
