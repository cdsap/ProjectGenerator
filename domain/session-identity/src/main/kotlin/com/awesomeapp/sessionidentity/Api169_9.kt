package com.awesomeapp.sessionidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api169_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api169_9 API"
    }
}
