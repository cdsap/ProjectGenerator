package com.awesomeapp.commentcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api206_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api206_3 API"
    }
}
