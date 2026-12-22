package com.awesomeapp.articlelogin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api140_7 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api140_7 API"
    }
}
