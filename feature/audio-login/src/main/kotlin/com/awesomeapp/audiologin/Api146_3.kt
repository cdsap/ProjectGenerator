package com.awesomeapp.audiologin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api146_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api146_3 API"
    }
}
