package com.awesomeapp.locationlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api111_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api111_3 API"
    }
}
