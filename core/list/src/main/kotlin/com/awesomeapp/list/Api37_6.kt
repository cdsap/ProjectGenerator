package com.awesomeapp.list

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api37_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api37_6 API"
    }
}
