package com.awesomeapp.reportlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api122_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api122_6 API"
    }
}
