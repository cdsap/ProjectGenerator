package com.awesomeapp.statuscheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api222_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api222_3 API"
    }
}
