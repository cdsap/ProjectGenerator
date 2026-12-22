package com.awesomeapp.calendarcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api78_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api78_3 API"
    }
}
