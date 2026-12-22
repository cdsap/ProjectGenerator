package com.awesomeapp.feedidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api156_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api156_3 API"
    }
}
