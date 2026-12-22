package com.awesomeapp.contactcart

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api247_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api247_6 API"
    }
}
