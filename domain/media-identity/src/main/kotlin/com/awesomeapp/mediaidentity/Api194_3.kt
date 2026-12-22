package com.awesomeapp.mediaidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api194_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api194_3 API"
    }
}
