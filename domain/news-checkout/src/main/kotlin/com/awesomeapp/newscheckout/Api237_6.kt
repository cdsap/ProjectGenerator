package com.awesomeapp.newscheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api237_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api237_6 API"
    }
}
