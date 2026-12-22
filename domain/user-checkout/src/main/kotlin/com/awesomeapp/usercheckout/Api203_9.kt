package com.awesomeapp.usercheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api203_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api203_9 API"
    }
}
