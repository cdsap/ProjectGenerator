package com.awesomeapp.articlecontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api91_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api91_9 API"
    }
}
