package com.awesomeapp.groupcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api213_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api213_3 API"
    }
}
