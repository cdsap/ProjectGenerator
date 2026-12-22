package com.awesomeapp.todoidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api183_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api183_3 API"
    }
}
