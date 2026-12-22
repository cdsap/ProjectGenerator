package com.awesomeapp.searchlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api110_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api110_6 API"
    }
}
