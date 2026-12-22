package com.awesomeapp.user

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api7_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api7_3 API"
    }
}
