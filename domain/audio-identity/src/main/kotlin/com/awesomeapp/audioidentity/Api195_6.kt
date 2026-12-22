package com.awesomeapp.audioidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api195_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api195_6 API"
    }
}
