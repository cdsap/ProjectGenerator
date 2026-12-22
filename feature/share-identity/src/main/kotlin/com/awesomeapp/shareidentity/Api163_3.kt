package com.awesomeapp.shareidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api163_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api163_3 API"
    }
}
