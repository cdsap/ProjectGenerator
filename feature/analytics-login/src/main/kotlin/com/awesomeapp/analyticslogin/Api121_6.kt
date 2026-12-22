package com.awesomeapp.analyticslogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api121_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api121_6 API"
    }
}
