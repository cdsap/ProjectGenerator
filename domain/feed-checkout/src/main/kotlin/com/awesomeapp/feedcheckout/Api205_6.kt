package com.awesomeapp.feedcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api205_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api205_6 API"
    }
}
