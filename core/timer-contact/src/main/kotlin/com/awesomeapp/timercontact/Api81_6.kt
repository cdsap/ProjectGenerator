package com.awesomeapp.timercontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api81_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api81_6 API"
    }
}
