package com.awesomeapp.sharelogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api114_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api114_3 API"
    }
}
