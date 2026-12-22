package com.awesomeapp.listlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api135_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api135_6 API"
    }
}
