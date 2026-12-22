package com.awesomeapp.maplogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api136_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api136_3 API"
    }
}
