package com.awesomeapp.push

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api1_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api1_3 API"
    }
}
