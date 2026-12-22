package com.awesomeapp.newscontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api90_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api90_3 API"
    }
}
