package com.awesomeapp.videocontact

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api93_6 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api93_6 API"
    }
}
