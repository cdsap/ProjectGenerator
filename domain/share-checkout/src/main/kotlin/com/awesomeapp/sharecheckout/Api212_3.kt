package com.awesomeapp.sharecheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api212_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api212_3 API"
    }
}
