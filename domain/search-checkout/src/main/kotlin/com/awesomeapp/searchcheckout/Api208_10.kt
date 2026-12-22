package com.awesomeapp.searchcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api208_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api208_10 API"
    }
}
