package com.awesomeapp.profilecheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api204_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api204_7 API"
    }
}
