package com.awesomeapp.checkout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api5_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api5_6 API"
    }
}
