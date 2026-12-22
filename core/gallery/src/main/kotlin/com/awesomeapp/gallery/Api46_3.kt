package com.awesomeapp.gallery

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api46_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api46_3 API"
    }
}
