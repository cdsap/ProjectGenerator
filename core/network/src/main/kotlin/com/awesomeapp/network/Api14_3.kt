package com.awesomeapp.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api14_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api14_3 API"
    }
}
