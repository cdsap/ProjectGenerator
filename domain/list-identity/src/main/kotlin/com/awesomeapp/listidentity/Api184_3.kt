package com.awesomeapp.listidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api184_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api184_3 API"
    }
}
