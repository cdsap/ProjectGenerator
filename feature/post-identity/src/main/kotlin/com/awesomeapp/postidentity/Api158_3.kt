package com.awesomeapp.postidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api158_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api158_3 API"
    }
}
