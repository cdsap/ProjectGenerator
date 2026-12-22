package com.awesomeapp.checkoutidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api152_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api152_3 API"
    }
}
