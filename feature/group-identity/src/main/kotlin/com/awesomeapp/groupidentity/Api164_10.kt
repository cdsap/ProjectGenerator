package com.awesomeapp.groupidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api164_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api164_10 API"
    }
}
