package com.awesomeapp.cartlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api104_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api104_7 API"
    }
}
