package com.awesomeapp.commentcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api206_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api206_6 API"
    }
}
