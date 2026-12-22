package com.awesomeapp.reportcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api220_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api220_7 API"
    }
}
