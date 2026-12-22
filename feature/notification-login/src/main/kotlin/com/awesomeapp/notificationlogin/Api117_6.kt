package com.awesomeapp.notificationlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api117_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api117_6 API"
    }
}
