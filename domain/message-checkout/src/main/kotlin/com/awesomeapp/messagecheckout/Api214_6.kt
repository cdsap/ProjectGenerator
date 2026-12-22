package com.awesomeapp.messagecheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api214_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api214_6 API"
    }
}
