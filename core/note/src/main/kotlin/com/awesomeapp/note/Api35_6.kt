package com.awesomeapp.note

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api35_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api35_6 API"
    }
}
