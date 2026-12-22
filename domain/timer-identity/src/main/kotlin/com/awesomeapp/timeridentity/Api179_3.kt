package com.awesomeapp.timeridentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api179_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api179_3 API"
    }
}
