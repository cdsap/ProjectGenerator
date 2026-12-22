package com.awesomeapp.checkoutcart

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api250_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api250_6 API"
    }
}
