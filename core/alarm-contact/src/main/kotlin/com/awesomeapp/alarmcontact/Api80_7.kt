package com.awesomeapp.alarmcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api80_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api80_7 API"
    }
}
