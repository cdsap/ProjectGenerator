package com.awesomeapp.listidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api184_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api184_10 API"
    }
}
