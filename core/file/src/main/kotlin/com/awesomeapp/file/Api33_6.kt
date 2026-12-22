package com.awesomeapp.file

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api33_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api33_6 API"
    }
}
