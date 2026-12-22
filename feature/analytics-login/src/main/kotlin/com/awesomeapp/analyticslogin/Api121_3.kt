package com.awesomeapp.analyticslogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api121_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api121_3 API"
    }
}
