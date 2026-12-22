package com.awesomeapp.taskidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api175_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api175_6 API"
    }
}
