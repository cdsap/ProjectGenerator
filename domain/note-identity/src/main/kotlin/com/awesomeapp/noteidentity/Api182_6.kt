package com.awesomeapp.noteidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api182_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api182_6 API"
    }
}
