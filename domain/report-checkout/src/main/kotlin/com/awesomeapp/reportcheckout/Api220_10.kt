package com.awesomeapp.reportcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api220_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api220_10 API"
    }
}
