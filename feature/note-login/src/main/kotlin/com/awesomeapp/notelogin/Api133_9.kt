package com.awesomeapp.notelogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api133_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api133_9 API"
    }
}
