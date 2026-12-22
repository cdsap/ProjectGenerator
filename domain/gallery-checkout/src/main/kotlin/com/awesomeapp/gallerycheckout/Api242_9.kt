package com.awesomeapp.gallerycheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api242_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api242_9 API"
    }
}
