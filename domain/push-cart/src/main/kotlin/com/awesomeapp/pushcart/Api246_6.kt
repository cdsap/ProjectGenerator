package com.awesomeapp.pushcart

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api246_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api246_6 API"
    }
}
