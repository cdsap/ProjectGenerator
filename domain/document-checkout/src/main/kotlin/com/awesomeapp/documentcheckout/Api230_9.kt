package com.awesomeapp.documentcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api230_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api230_9 API"
    }
}
