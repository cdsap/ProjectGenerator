package com.awesomeapp.cartcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api202_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api202_6 API"
    }
}
