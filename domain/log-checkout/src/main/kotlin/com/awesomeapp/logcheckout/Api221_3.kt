package com.awesomeapp.logcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api221_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api221_3 API"
    }
}
