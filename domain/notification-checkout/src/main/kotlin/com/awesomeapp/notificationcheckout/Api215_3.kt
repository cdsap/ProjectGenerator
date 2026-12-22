package com.awesomeapp.notificationcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api215_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api215_3 API"
    }
}
