package com.awesomeapp.contactcart

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api247_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api247_3 API"
    }
}
