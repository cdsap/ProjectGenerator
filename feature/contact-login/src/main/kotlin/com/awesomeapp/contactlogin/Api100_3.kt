package com.awesomeapp.contactlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api100_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api100_3 API"
    }
}
