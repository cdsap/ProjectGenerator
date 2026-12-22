package com.awesomeapp.checkoutidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api152_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api152_10 API"
    }
}
