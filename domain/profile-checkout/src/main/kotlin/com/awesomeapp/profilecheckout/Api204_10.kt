package com.awesomeapp.profilecheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api204_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api204_10 API"
    }
}
