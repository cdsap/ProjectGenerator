package com.awesomeapp.photologin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api143_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api143_9 API"
    }
}
