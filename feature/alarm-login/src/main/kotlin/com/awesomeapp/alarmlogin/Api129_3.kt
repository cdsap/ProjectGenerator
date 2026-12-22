package com.awesomeapp.alarmlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api129_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api129_3 API"
    }
}
