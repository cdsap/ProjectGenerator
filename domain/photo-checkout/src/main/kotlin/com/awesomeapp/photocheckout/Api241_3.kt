package com.awesomeapp.photocheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api241_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api241_3 API"
    }
}
