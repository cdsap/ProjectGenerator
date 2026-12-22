package com.awesomeapp.articleidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api189_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api189_9 API"
    }
}
