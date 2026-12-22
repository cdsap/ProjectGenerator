package com.awesomeapp.postlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api109_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api109_6 API"
    }
}
