package com.awesomeapp.photo

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api45_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api45_6 API"
    }
}
