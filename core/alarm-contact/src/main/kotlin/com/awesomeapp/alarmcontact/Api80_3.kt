package com.awesomeapp.alarmcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api80_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api80_3 API"
    }
}
