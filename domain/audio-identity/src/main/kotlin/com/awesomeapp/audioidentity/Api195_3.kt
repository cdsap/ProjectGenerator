package com.awesomeapp.audioidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api195_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api195_3 API"
    }
}
