package com.awesomeapp.logidentity

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class Api172_3 {
    suspend fun fetchData(): String = withContext(Dispatchers.IO) {
        "Data from Api172_3 API"
    }
}
