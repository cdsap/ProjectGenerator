package com.awesomeapp.audiocontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api97_9 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api97_9 API"
    }
}
