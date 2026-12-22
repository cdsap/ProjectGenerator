package com.awesomeapp.identitycheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api200_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api200_10 API"
    }
}
