package com.awesomeapp.reportcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api220_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api220_3 API"
    }
}
