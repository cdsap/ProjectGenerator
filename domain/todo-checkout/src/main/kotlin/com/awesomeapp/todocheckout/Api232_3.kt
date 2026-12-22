package com.awesomeapp.todocheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api232_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api232_3 API"
    }
}
