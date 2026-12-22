package com.awesomeapp.logincheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api199_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api199_9 API"
    }
}
