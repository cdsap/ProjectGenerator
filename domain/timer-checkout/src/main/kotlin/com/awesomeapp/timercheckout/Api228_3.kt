package com.awesomeapp.timercheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api228_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api228_3 API"
    }
}
