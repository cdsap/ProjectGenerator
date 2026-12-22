package com.awesomeapp.event

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api30_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api30_6 API"
    }
}
