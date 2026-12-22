package com.awesomeapp.alarmcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api227_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api227_6 API"
    }
}
