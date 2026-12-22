package com.awesomeapp.calendarlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api127_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api127_3 API"
    }
}
