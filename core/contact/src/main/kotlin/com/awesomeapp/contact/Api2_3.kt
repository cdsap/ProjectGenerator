package com.awesomeapp.contact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api2_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api2_3 API"
    }
}
