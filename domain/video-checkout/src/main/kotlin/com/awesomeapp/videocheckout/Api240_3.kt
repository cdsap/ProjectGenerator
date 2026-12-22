package com.awesomeapp.videocheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api240_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api240_3 API"
    }
}
