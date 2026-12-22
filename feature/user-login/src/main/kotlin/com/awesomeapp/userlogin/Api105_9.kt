package com.awesomeapp.userlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api105_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api105_9 API"
    }
}
