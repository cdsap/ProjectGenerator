package com.awesomeapp.documentlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api132_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api132_10 API"
    }
}
