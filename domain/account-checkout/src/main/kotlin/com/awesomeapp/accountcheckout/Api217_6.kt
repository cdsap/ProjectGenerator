package com.awesomeapp.accountcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api217_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api217_6 API"
    }
}
