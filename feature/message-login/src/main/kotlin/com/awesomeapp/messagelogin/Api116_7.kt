package com.awesomeapp.messagelogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api116_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api116_7 API"
    }
}
