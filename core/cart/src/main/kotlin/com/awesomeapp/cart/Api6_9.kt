package com.awesomeapp.cart

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api6_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api6_9 API"
    }
}
