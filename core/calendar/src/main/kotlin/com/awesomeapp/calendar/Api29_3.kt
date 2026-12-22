package com.awesomeapp.calendar

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api29_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api29_3 API"
    }
}
