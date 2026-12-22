package com.awesomeapp.mapcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api234_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api234_6 API"
    }
}
