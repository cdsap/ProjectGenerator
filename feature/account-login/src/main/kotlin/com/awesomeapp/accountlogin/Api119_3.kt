package com.awesomeapp.accountlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api119_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api119_3 API"
    }
}
