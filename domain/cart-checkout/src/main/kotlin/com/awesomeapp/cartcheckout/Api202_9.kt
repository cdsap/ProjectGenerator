package com.awesomeapp.cartcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api202_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api202_9 API"
    }
}
