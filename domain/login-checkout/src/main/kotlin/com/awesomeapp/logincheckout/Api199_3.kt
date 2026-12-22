package com.awesomeapp.logincheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api199_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api199_3 API"
    }
}
