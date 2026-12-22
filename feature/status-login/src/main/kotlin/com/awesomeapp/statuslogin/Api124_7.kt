package com.awesomeapp.statuslogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api124_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api124_7 API"
    }
}
