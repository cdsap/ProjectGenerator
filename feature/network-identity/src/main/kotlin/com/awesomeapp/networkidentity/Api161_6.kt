package com.awesomeapp.networkidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api161_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api161_6 API"
    }
}
