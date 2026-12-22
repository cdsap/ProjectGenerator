package com.awesomeapp.newscontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api90_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api90_6 API"
    }
}
