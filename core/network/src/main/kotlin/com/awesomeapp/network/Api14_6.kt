package com.awesomeapp.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api14_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api14_6 API"
    }
}
