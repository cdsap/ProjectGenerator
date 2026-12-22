package com.awesomeapp.logcontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api74_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api74_3 API"
    }
}
