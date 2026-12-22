package com.awesomeapp.notificationcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api68_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api68_10 API"
    }
}
