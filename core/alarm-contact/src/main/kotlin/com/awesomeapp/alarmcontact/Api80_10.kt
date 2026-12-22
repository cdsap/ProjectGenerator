package com.awesomeapp.alarmcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api80_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api80_10 API"
    }
}
