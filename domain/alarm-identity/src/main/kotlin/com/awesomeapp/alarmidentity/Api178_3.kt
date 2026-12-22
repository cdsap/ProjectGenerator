package com.awesomeapp.alarmidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api178_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api178_3 API"
    }
}
