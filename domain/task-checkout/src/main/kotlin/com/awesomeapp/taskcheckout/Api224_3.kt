package com.awesomeapp.taskcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api224_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api224_3 API"
    }
}
