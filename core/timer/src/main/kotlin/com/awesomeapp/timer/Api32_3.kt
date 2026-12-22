package com.awesomeapp.timer

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api32_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api32_3 API"
    }
}
