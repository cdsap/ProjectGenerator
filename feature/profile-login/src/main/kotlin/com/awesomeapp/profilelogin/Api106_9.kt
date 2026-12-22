package com.awesomeapp.profilelogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api106_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api106_9 API"
    }
}
