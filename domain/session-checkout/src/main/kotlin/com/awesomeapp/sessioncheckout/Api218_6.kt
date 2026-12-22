package com.awesomeapp.sessioncheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api218_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api218_6 API"
    }
}
