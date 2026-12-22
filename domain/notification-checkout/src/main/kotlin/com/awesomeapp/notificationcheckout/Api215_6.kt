package com.awesomeapp.notificationcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api215_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api215_6 API"
    }
}
