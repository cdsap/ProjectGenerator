package com.awesomeapp.sync

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api15_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api15_3 API"
    }
}
