package com.awesomeapp.documentcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api230_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api230_6 API"
    }
}
