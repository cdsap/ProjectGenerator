package com.awesomeapp.photologin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api143_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api143_3 API"
    }
}
