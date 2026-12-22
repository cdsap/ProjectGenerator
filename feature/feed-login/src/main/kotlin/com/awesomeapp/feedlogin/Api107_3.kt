package com.awesomeapp.feedlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api107_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api107_3 API"
    }
}
