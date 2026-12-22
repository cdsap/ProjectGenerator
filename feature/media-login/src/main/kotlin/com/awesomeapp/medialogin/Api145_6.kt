package com.awesomeapp.medialogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api145_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api145_6 API"
    }
}
