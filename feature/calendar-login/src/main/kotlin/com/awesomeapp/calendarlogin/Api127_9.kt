package com.awesomeapp.calendarlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api127_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api127_9 API"
    }
}
