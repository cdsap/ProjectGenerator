package com.awesomeapp.statuslogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api124_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api124_10 API"
    }
}
