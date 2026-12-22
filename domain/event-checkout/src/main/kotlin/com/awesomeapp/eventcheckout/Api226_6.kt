package com.awesomeapp.eventcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api226_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api226_6 API"
    }
}
