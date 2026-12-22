package com.awesomeapp.sessioncontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api71_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api71_9 API"
    }
}
