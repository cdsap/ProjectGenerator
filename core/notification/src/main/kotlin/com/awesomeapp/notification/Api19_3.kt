package com.awesomeapp.notification

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api19_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api19_3 API"
    }
}
