package com.awesomeapp.videologin

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api142_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api142_3 API"
    }
}
