package com.awesomeapp.documentidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api181_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api181_6 API"
    }
}
