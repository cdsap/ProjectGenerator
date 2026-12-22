package com.awesomeapp.checkoutcart

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api250_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api250_3 API"
    }
}
