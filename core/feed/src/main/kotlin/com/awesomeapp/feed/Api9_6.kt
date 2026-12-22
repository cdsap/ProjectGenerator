package com.awesomeapp.feed

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api9_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api9_6 API"
    }
}
