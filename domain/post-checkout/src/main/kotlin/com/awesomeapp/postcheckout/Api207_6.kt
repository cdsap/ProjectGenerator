package com.awesomeapp.postcheckout

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api207_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api207_6 API"
    }
}
