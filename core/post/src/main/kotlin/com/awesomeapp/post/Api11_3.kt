package com.awesomeapp.post

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api11_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api11_3 API"
    }
}
