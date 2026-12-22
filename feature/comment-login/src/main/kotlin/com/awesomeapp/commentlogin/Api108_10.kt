package com.awesomeapp.commentlogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api108_10 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api108_10 API"
    }
}
