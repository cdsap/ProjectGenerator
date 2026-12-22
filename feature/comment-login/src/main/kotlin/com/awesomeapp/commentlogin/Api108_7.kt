package com.awesomeapp.commentlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api108_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api108_7 API"
    }
}
