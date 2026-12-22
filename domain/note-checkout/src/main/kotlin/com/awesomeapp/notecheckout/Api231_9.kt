package com.awesomeapp.notecheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api231_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api231_9 API"
    }
}
