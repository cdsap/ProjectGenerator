package com.awesomeapp.mediacheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api243_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api243_3 API"
    }
}
