package com.awesomeapp.gallery

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api46_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api46_6 API"
    }
}
