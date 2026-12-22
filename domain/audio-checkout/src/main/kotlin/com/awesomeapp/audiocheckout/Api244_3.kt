package com.awesomeapp.audiocheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api244_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api244_3 API"
    }
}
