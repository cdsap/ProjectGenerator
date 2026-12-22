package com.awesomeapp.newsidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api188_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api188_3 API"
    }
}
