package com.awesomeapp.commentidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api157_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api157_3 API"
    }
}
