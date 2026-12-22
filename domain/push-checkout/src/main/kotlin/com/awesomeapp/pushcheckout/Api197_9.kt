package com.awesomeapp.pushcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api197_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api197_9 API"
    }
}
