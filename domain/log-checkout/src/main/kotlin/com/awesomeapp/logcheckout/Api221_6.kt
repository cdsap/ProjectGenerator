package com.awesomeapp.logcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api221_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api221_6 API"
    }
}
