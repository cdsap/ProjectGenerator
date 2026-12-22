package com.awesomeapp.taskidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api175_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api175_3 API"
    }
}
