package com.awesomeapp.messageidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api165_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api165_3 API"
    }
}
