package com.awesomeapp.loglogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api123_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api123_6 API"
    }
}
